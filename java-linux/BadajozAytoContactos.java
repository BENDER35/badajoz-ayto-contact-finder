import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BadajozAytoContactos {

    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";

    // URLs principales del ayuntamiento de Badajoz
    private static final String[] URLS_PRINCIPALES = {
        "https://ayto-badajoz.es",
        "https://ayto-badajoz.es/servicios",
        "https://ayto-badajoz.es/contacto",
        "https://ayto-badajoz.es/ayuntamiento"
    };

    public static void main(String[] args) {
        System.out.println("=== Búsqueda de datos de contacto - Ayuntamiento de Badajoz ===\n");

        // Parse arguments
        String domain = "";
        String reference = "";

        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-d") || args[i].equals("--domain")) {
                i++;
                if (i < args.length) domain = args[i];
            } else if (args[i].equals("-r") || args[i].equals("--reference")) {
                i++;
                if (i < args.length) reference = args[i];
            }
        }

        if (domain.isEmpty()) {
            System.out.println("Error: Se requiere el dominio (-d/--domain)");
            System.out.println("Uso: java BadajozAytoContactos -d ayto-badajoz.es -r 'Nombre Referencia'");
            return;
        }

        System.out.println("Dominio: " + domain);
        System.out.println("Persona de referencia: " + reference + "\n");

        for (String urlBase : URLS_PRINCIPALES) {
            try {
                System.out.println("Probando URL: " + urlBase);
                String html = fetchHtml(urlBase);
                System.out.println("Título: " + extractTitle(html));

                System.out.println("Teléfonos de contacto:");
                extractPhones(html);

                System.out.println("Correos electrónicos:");
                extractEmails(html);

                System.out.println("Direcciones:");
                extractAddresses(html);

                System.out.println(new String(new char[80]).replace("\0", "-"));
                break; // Si una URL funciona, salir del bucle
            } catch (Exception e) {
                System.out.println("  Falló: " + (e.getMessage() != null ? e.getMessage() : "error desconocido"));
            }
        }

        System.out.println("\n=== Fin de la búsqueda ===");
    }

    private static String fetchHtml(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", USER_AGENT);
        conn.setInstanceFollowRedirects(true);
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.connect();

        int responseCode = conn.getResponseCode();

        if (responseCode != HttpURLConnection.HTTP_OK) {
            throw new RuntimeException("HTTP error code: " + responseCode);
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String inputLine;

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        conn.disconnect();
        return response.toString();
    }

    private static String extractTitle(String html) {
        Pattern p = Pattern.compile("<title>(.*?)</title>", Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(html);
        if (m.find()) {
            return m.group(1);
        }
        return "Sin título";
    }

    /**
     * Extrae teléfonos usando múltiples patrones mejorados
     */
    private static void extractPhones(String html) {
        boolean found = false;

        // Patrón 1: Enlaces tel:
        Pattern p1 = Pattern.compile("<a[^>]*href=\"tel:[^\"]*\"[^>]*>(?<text>[^<]+)</a>", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group("text").trim();
            if (!text.isEmpty() && text.length() > 2) {
                System.out.println("  - " + text);
                found = true;
            }
        }

        // Patrón 2: Teléfonos en formato español (925 XXX XXX)
        if (!found) {
            Pattern p2 = Pattern.compile("(?<phone>925\\s?\\d{3}\\s?\\d{3})", Pattern.CASE_INSENSITIVE);
            Matcher m2 = p2.matcher(html);
            while (m2.find()) {
                System.out.println("  - " + m2.group("phone").trim());
                found = true;
            }
        }

        // Patrón 3: Buscar 092 (atención ciudadana)
        if (!found) {
            Pattern p3 = Pattern.compile("092", Pattern.CASE_INSENSITIVE);
            Matcher m3 = p3.matcher(html);
            if (m3.find()) {
                System.out.println("  - 092 (atención ciudadana)");
                found = true;
            }
        }

        if (!found) {
            System.out.println("  No se encontraron números de teléfono específicos");
        }
    }

    /**
     * Extrae correos electrónicos con patrones mejorados
     */
    private static void extractEmails(String html) {
        boolean found = false;

        // Patrón principal: enlaces mailto:
        Pattern p1 = Pattern.compile("<a[^>]*href=\"mailto:[^\"]*\"[^>]*>(?<text>[^<]+)</a>", Pattern.CASE_INSENSITIVE);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group("text").trim();
            if (!text.isEmpty() && !text.startsWith("@")) {
                System.out.println("  - " + text);
                found = true;
            }
        }

        // Patrón secundario: emails sueltos en texto
        if (!found) {
            Pattern p2 = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", Pattern.CASE_INSENSITIVE);
            Matcher m2 = p2.matcher(html);
            while (m2.find()) {
                String email = m2.group();
                if (!email.contains("://") && !email.contains("http")) {
                    System.out.println("  - " + email);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("  No se encontraron correos electrónicos");
        }
    }

    /**
     * Extrae direcciones con patrones más específicos
     */
    private static void extractAddresses(String html) {
        boolean found = false;

        // Patrón 1: Párrafos con dirección
        Pattern p1 = Pattern.compile("<(p|div)[^>]*>(?<text>[^<]{10,200}</(p|div)>", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m1 = p1.matcher(html);
        while (m1.find()) {
            String text = m1.group("text").trim();
            if (!text.isEmpty() && text.length() > 5 && 
                (text.toLowerCase().contains("calle") || text.toLowerCase().contains("avda") || text.toLowerCase().contains("plaza"))) {
                // Remove HTML tags
                text = text.replaceAll("<[^>]+>", "").trim();
                if (text.length() > 5) {
                    System.out.println("  - " + text);
                    found = true;
                }
            }
        }

        // Patrón 2: Direcciones completas con patrones de calle, ciudad, código postal
        if (!found) {
            Pattern[] dirPatterns = {
                Pattern.compile("(?:Calle|C|Avda|Av|Plaza|Pl)[^<]{10,200}", Pattern.CASE_INSENSITIVE | Pattern.DOTALL),
                Pattern.compile("(?<dir>Plaza[^<]{5,200})", Pattern.CASE_INSENSITIVE | Pattern.DOTALL)
            };
            for (Pattern pDir : dirPatterns) {
                Matcher m3 = pDir.matcher(html);
                while (m3.find()) {
                    String text = m3.group().replaceAll("<[^>]*>", "").trim();
                    if (text.length() > 5) {
                        System.out.println("  - " + text);
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("  No se encontraron direcciones específicas");
        }
    }
}
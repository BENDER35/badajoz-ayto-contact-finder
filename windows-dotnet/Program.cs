using System;
using System.Collections.Generic;
using System.Linq;
using System.Net.Http;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading.Tasks;

namespace BadajozAytoContactos;

class Program
{
    private static readonly HttpClient _httpClient = new HttpClient()
    {
        Timeout = TimeSpan.FromSeconds(30)
    };

    static async Task Main(string[] args)
    {
        Console.WriteLine("=== Búsqueda de datos de contacto - Ayuntamiento de Badajoz ===\n");

        // Parse arguments
        string domain = "";
        string reference = "";

        for (int i = 0; i < args.Length; i++)
        {
            if (args[i] == "-d" || args[i] == "--domain")
            {
                i++;
                if (i < args.Length) domain = args[i];
            }
            else if (args[i] == "-r" || args[i] == "--reference")
            {
                i++;
                if (i < args.Length) reference = args[i];
            }
            else if (args[i] == "--out")
            {
                i++;
                if (i < args.Length) /* output dir */;
            }
        }

        if (string.IsNullOrEmpty(domain))
        {
            Console.WriteLine("Error: Se requiere el dominio (-d/--domain)");
            Console.WriteLine("Uso: BadajozAytoContactos -d ayto-badajoz.es -r 'Nombre Referencia'");
            return;
        }

        Console.WriteLine($"Dominio: {domain}");
        Console.WriteLine($"Persona de referencia: {reference}\n");

        // URLs principales del ayuntamiento de Badajoz
        var urls = new[]
        {
            $"https://{domain}",
            $"https://{domain}/servicios",
            $"https://{domain}/contacto",
            $"https://{domain}/ayuntamiento"
        };

        foreach (var url in urls)
        {
            Console.WriteLine($"Consultando: {url}");
            try
            {
                var html = await _httpClient.GetStringAsync(url);
                ExtractContacts(html);

                Console.WriteLine(new string('-', 80));
            }
            catch (Exception ex)
            {
                Console.WriteLine($"Error al consultar {url}: {ex.Message}");
            }
        }

        Console.WriteLine("\n=== Fin de la búsqueda ===");
    }

    static void ExtractContacts(string html)
    {
        // Extract title
        var titleMatch = Regex.Match(html, "<title>(?<title>[^<]+)</title>", RegexOptions.IgnoreCase);
        var title = titleMatch.Success ? titleMatch.Groups["title"].Value : "Sin título";
        Console.WriteLine($"Título: {title}\n");

        // Extract phones
        Console.WriteLine("Teléfonos de contacto:");
        ExtractPhones(html);

        // Extract emails
        Console.WriteLine("\nCorreos electrónicos:");
        ExtractEmails(html);

        // Extract addresses
        Console.WriteLine("\nDirecciones:");
        ExtractAddresses(html);

        // Separator
        Console.WriteLine(new string('-', 80));
    }

    static void ExtractPhones(string html)
    {
        bool found = false;

        // Patrón 1: Enlaces tel:
        var phoneNodes = Regex.Matches(html, "<a[^>]*href=\"tel:[^\"]*\"[^>]*>(?<text>[^<]+)</a>", RegexOptions.IgnoreCase);
        foreach (Match match in phoneNodes)
        {
            var phone = match.Groups["text"].Value.Trim();
            if (!string.IsNullOrEmpty(phone) && phone.Length > 2)
            {
                Console.WriteLine($"  - {phone}");
                found = true;
            }
        }

        // Patrón 2: Teléfonos en formato español (925 XXX XXX)
        if (!found)
        {
            var phonePattern = Regex.Matches(html, "(?<phone>925\\s?\\d{3}\\s?\\d{3})", RegexOptions.IgnoreCase);
            foreach (Match match in phonePattern)
            {
                Console.WriteLine($"  - {match.Groups["phone"].Value}");
                found = true;
            }
        }

        // Patrón 3: Buscar 092 (atención ciudadana)
        if (!found)
        {
            var titleLower = html.ToLowerInvariant();
            if (titleLower.Contains("092"))
            {
                Console.WriteLine("  - 092 (atención ciudadana)");
                found = true;
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron números de teléfono específicos");
        }
    }

    static void ExtractEmails(string html)
    {
        bool found = false;

        // Patrón 1: Enlaces mailto:
        var emailNodes = Regex.Matches(html, "<a[^>]*href=\"mailto:[^\"]*\"[^>]*>(?<text>[^<]+)</a>", RegexOptions.IgnoreCase);
        foreach (Match match in emailNodes)
        {
            var email = match.Groups["text"].Value.Trim();
            if (!string.IsNullOrEmpty(email))
            {
                Console.WriteLine($"  - {email}");
                found = true;
            }
        }

        // Patrón 2: Emails en texto suelto
        if (!found)
        {
            var emailPattern = Regex.Matches(html, "(?<email>[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,})", RegexOptions.IgnoreCase);
            foreach (Match match in emailPattern)
            {
                Console.WriteLine($"  - {match.Groups["email"].Value}");
                found = true;
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron correos electrónicos");
        }
    }

    static void ExtractAddresses(string html)
    {
        bool found = false;

        // Patrón 1: Direcciones con calle, avda, plaza, etc.
        var addressPattern = Regex.Matches(html, "(?<address>(?:Calle|C|Avda|Av|Plaza|Pl|Urbanización|Urban)[^<]{10,200})", RegexOptions.IgnoreCase);
        foreach (Match match in addressPattern)
        {
            var addr = Regex.Replace(match.Groups["address"].Value, "<[^>]+>", "").Trim();
            if (!string.IsNullOrEmpty(addr) && addr.Length > 5)
            {
                Console.WriteLine($"  - {addr}");
                found = true;
            }
        }

        if (!found)
        {
            Console.WriteLine("  No se encontraron direcciones específicas");
        }
    }
}
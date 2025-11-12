import java.net.http.*;
import java.net.URI;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Scanner;

public class ConversorDeMoedas {

    // Método para obter a taxa de câmbio em tempo real
    private static double obterTaxa(String moedaOrigem, String moedaDestino) {
        try {
            // URL da API gratuita
            String urlStr = "https://v6.exchangerate-api.com/v6/7043d5cc290614e299df8b6e/latest/" + moedaOrigem;

            // Cria cliente HTTP e envia a requisição
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlStr))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Analisa a resposta JSON
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

            // Verifica se a resposta foi bem-sucedida
            if (!json.get("result").getAsString().equals("success")) {
                return -1;
            }

            // Obtém as taxas de câmbio e extrai a moeda desejada
            JsonObject rates = json.getAsJsonObject("conversion_rates");
            double taxa = rates.get(moedaDestino).getAsDouble();

            return taxa;

        } catch (Exception e) {
            System.out.println("Erro ao obter taxa de câmbio: " + e);

            return -1;
        }
    }

    // Método principal com o menu
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== CONVERSOR DE MOEDAS ===");
            System.out.println("1. Dólar (USD) → Real (BRL)");
            System.out.println("2. Real (BRL) → Dólar (USD)");
            System.out.println("3. Euro (EUR) → Real (BRL)");
            System.out.println("4. Real (BRL) → Euro (EUR)");
            System.out.println("5. Libra (GBP) → Real (BRL)");
            System.out.println("6. Real (BRL) → Libra (GBP)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            if (opcao == 0) {
                System.out.println("Programa encerrado.");
                break;
            }

            System.out.print("Digite o valor a converter: ");
            double valor = scanner.nextDouble();

            String moedaOrigem = "";
            String moedaDestino = "";

            switch (opcao) {
                case 1 -> { moedaOrigem = "USD"; moedaDestino = "BRL"; }
                case 2 -> { moedaOrigem = "BRL"; moedaDestino = "USD"; }
                case 3 -> { moedaOrigem = "EUR"; moedaDestino = "BRL"; }
                case 4 -> { moedaOrigem = "BRL"; moedaDestino = "EUR"; }
                case 5 -> { moedaOrigem = "GBP"; moedaDestino = "BRL"; }
                case 6 -> { moedaOrigem = "BRL"; moedaDestino = "GBP"; }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            double taxa = obterTaxa(moedaOrigem, moedaDestino);
            if (taxa == -1) {
                System.out.println("Erro ao obter taxa de câmbio.");
            } else {
                double convertido = valor * taxa;
                System.out.printf("%.2f %s = %.2f %s%n", valor, moedaOrigem, convertido, moedaDestino);
            }
        }

        scanner.close();
    }
}

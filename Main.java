import java.util.ArrayList;
import java.util.List;

public class LojaGames {
    public static void main(String[] args) {
        // 🎮 Criar lista de jogos disponíveis
        List<Game> catalogo = new ArrayList<>();
        catalogo.add(new Game("Minecraft", 99.99, "Aventura", 10));
        catalogo.add(new Game("The Witcher 3", 199.99, "RPG", 18));
        catalogo.add(new Game("FIFA 21", 249.99, "Esporte", 0));
        catalogo.add(new Game("Stardew Valley", 24.99, "Simulação", 0));
        catalogo.add(new Game("Celeste", 39.99, "Plataforma", 0));

        // 👤 Criar cliente com saldo inicial de R$ 200,00
        Cliente cliente = new Cliente("Renan", "renan@email.com", 200.00);

        // 📌 Estratégia: comprar jogos do mais barato para o mais caro (maximizar quantidade)
        catalogo.sort((g1, g2) -> Double.compare(g1.getPreco(), g2.getPreco()));

        // 💰 Tentar comprar cada jogo na ordem
        for (Game g : catalogo) {
            cliente.comprarGame(g);
        }

        // 📊 Exibir resultados finais
        List<Game> comprados = cliente.getGamesComprados();
        System.out.println("\n📊 RESULTADO FINAL 📊");
        System.out.println("Total de jogos comprados: " + comprados.size());
        System.out.println("Saldo restante: R$" + String.format("%.2f", cliente.getGamesComprados().isEmpty() ? 200.00 : cliente.getGamesComprados().stream().mapToDouble(Game::getPreco).reduce(200.00, (saldo, preco) -> saldo - preco)));
        System.out.println("\nLista de jogos comprados:");
        cliente.exibirGamesComprados();
    }
}

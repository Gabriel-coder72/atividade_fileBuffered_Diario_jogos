package atividadeFileeBuffered.DiarioDeJogos;

public class main {
    public static void main(String[] args) {
        GerenciadorJogos gerenciador = new GerenciadorJogos();

        System.out.println("= GERENCIADOR DE JOGOS =\n");


        System.out.println("--- Salvando jogos ---");
        gerenciador.salvarJogos();


        System.out.println("--- Lendo jogos ---");
        gerenciador.lerJogos();
    }
}

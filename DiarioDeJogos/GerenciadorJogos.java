package atividadeFileeBuffered.DiarioDeJogos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GerenciadorJogos {

    public void salvarJogos() {
        String[] jogos = {
                "Manhunt",
                "Manhunt 2",
                "Postal Redux",
                "Postal 2",
                "Hatred"
        };
        BufferedWriter writer = null;

        try {
            writer = new BufferedWriter(new FileWriter("meus_jogos.txt"));

            for (String jogo : jogos) {
                writer.write(jogo);
                writer.newLine();
            }
            System.out.println("Arquivo 'meus_jogos.txt' criado com sucesso!");
            System.out.println("5 jogos foram salvos no arquivo. \n");

        } catch (IOException e) {
            System.err.println("Erro ao tentar escrever no arquivo!");
            System.err.println("Motivo: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
                }
            }
        }
    }

    public void lerJogos() {
        BufferedReader reader = null;

        try {

            reader = new BufferedReader(new FileReader("meus_jogos.txt"));

            System.out.println("=== Lista de jogos Salvos ===");
            String linha;
            int contador = 0;


            while ((linha = reader.readLine()) != null) {
                System.out.println(contador + 1 + ". " + linha); // Imprime o jogo atual
                contador++;
            }


            if (contador == 0) {
                System.out.println("O arquivo está vazio 👍🏾");
            }

        } catch (IOException e) {
            System.err.println("\nErro ao tentar ler o arquivo 'meus_jogos.txt'!");
            System.err.println("Motivo: " + e.getMessage());
            System.err.println("Dica: Execute o método salvarJogos() primeiro para criar o arquivo.");
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
                }
            }
        }
    }
}
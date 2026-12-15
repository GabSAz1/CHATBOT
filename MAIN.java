package CHATBOT;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Classe principal: le a frase, executa as etapas do chatbot e mostra o resultado.
 * @author Gabriel Scolfaro de Azeredo
 */
public class MAIN {

    /**
     * Etapa 1: DICIONARIO separa e valida os tokens.
     * Etapa 2: RESPOSTAS recebe os tokens validos e escolhe a resposta.
     * @param args nao utilizado
     * @throws IOException erro na leitura do teclado
     */
    public static void main(String[] args) throws IOException {

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("\nDigite a frase: ");
        String frase = teclado.readLine();

        // Etapa 1:
        DICIONARIO d = new DICIONARIO();
        d.setFrase(frase);
        d.processar();

        if (d.getQtdeDicionario() == -1) {
            System.out.println("Erro ao abrir o arquivo palavras.txt.");
        } else {
            // Etapa 2:
            RESPOSTAS r = new RESPOSTAS();
            r.setFrase(frase);
            r.setValidas(d.getValidas());
            r.processar();

            MENSAGEM[] etapas = new MENSAGEM[2];
            etapas[0] = d;
            etapas[1] = r;

            for (int i = 0; i < etapas.length; i++) {
                System.out.println("\n" + etapas[i]);
            }
        }
    }
}

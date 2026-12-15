package CHATBOT;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Recebe os tokens validos do DICIONARIO, le o arquivo respostas.txt
 * (base de conhecimento) e escolhe a resposta do cadastro com mais
 * palavras-chave em comum. Herda de MENSAGEM.
 * @author Gabriel Scolfaro de Azeredo
 */
public class RESPOSTAS extends MENSAGEM {

    protected String[] validas;         // tokens validos recebidos do DICIONARIO
    protected int qtdeValidas;
    protected String[][] palavrasChave; // palavras-chave de cada cadastro
    protected int[] qtdePalavras;       // quantas palavras-chave cada cadastro tem
    protected String[] resposta;        // resposta de cada cadastro
    protected int quantidade;           // quantidade de cadastros
    protected String respostaFinal;     // resposta escolhida para a frase
    protected String avisoEmpate;       // mensagem mostrada quando ha empate

    /**
     * Construtor: inicia todos os vetores vazios.
     */
    public RESPOSTAS() {
        frase = "";
        chave = 0;
        validas = new String[0];
        qtdeValidas = 0;
        palavrasChave = new String[0][0];
        qtdePalavras = new int[0];
        resposta = new String[0];
        quantidade = 0;
        respostaFinal = "";
        avisoEmpate = "";
    }

    /**
     * Recebe os tokens validos. Chamar depois de setFrase.
     * @param v tokens validos aprovados pelo DICIONARIO
     */
    public void setValidas(String[] v) {
        if (v == null) {
            validas = new String[0];
        } else {
            validas = new String[v.length];
            for (int i = 0; i < v.length; i++) {
                validas[i] = v[i];
            }
        }
        qtdeValidas = validas.length;
        setChave(qtdeValidas);
    }

    /**
     * Le o arquivo respostas.txt em duas passadas. Cada cadastro termina com
     * uma linha RESPOSTA; a linha seguinte e o texto da resposta.
     * @return quantidade de cadastros lidos, ou -1 se der erro no arquivo
     */
    public int lerRespostas() {
        String nm = "respostas.txt";
        String linha;
        int qtdeLinhas = 0;
        int qtdeRespostas = 0;

        try {
            // Primeira leitura: conta as linhas e os cadastros.
            BufferedReader arq = new BufferedReader(new FileReader(nm));

            while ((linha = arq.readLine()) != null) {
                qtdeLinhas++;
                if (linha.equals("RESPOSTA")) {
                    qtdeRespostas++;
                }
            }
            arq.close();

            quantidade = qtdeRespostas;
            palavrasChave = new String[quantidade][qtdeLinhas];
            qtdePalavras = new int[quantidade];
            resposta = new String[quantidade];

            // Segunda leitura: guarda as palavras-chave e as respostas.
            arq = new BufferedReader(new FileReader(nm));
            int cadastro = 0;

            while ((linha = arq.readLine()) != null) {
                if (linha.equals("RESPOSTA")) {
                    resposta[cadastro] = arq.readLine();
                    cadastro++;
                } else if (!linha.equals("") && cadastro < quantidade) {
                    palavrasChave[cadastro][qtdePalavras[cadastro]] = linha;
                    qtdePalavras[cadastro]++;
                }
            }
            arq.close();

        } catch (IOException e) {
            quantidade = 0;
            palavrasChave = new String[0][0];
            qtdePalavras = new int[0];
            resposta = new String[0];
            return -1;
        }

        return quantidade;
    }

    /**
     * @param termo palavra-chave de um cadastro
     * @return true se a palavra-chave esta entre os tokens validos
     */
    private boolean temToken(String termo) {
        for (int i = 0; i < qtdeValidas; i++) {
            if (termo.equals(validas[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * Da 1 ponto para cada palavra-chave encontrada e escolhe o cadastro com
     * maior pontuacao. Em caso de empate, usa a brincadeira "Minha mae mandou
     * eu escolher esse daqui, mas como eu sou teimoso, escolho esse daqui"
     * (15 palavras), comecando pelo tamanho da frase.
     * @return o texto da resposta escolhida
     */
    public String selecionarResposta() {
        int[] pontos = new int[quantidade];
        int maior = 0;

        for (int i = 0; i < quantidade; i++) {
            for (int j = 0; j < qtdePalavras[i]; j++) {
                if (temToken(palavrasChave[i][j])) {
                    pontos[i]++;
                }
            }
            if (pontos[i] > maior) {
                maior = pontos[i];
            }
        }

        if (maior == 0) {
            return "Desculpe, nao encontrei uma resposta para sua pergunta.";
        }

        // Guarda quais cadastros empataram com a maior pontuacao.
        int[] candidatos = new int[quantidade];
        int empatados = 0;

        for (int i = 0; i < quantidade; i++) {
            if (pontos[i] == maior) {
                candidatos[empatados] = i;
                empatados++;
            }
        }

        if (empatados == 1) {
            return resposta[candidatos[0]];
        }

        // Empate:
        int posicao = (frase.length() + 14) % empatados;

        avisoEmpate = "Empate entre " + empatados + " respostas! "
                + "Minha mae mandou eu escolher esse daqui, "
                + "mas como eu sou teimoso, escolho esse daqui!";

        return resposta[candidatos[posicao]];
    }

    /**
     * Em RESPOSTAS, processar le o arquivo e escolhe a resposta.
     */
    @Override
    public void processar() {
        avisoEmpate = "";

        if (lerRespostas() == -1) {
            respostaFinal = "Erro ao abrir o arquivo respostas.txt.";
        } else {
            respostaFinal = selecionarResposta();
        }
    }

    /**
     * @return a resposta escolhida para a frase
     */
    public String getRespostaFinal() {
        return respostaFinal;
    }

    /**
     * @return quantidade de cadastros da base de conhecimento
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * @param posicao indice do cadastro
     * @return a resposta do cadastro, ou null se a posicao for invalida
     */
    public String getResposta(int posicao) {
        if (posicao < 0 || posicao >= quantidade) {
            return null;
        }
        return resposta[posicao];
    }

    /**
     * Troca o texto da resposta de um cadastro.
     * @param posicao indice do cadastro
     * @param novaResposta novo texto
     */
    public void setResposta(int posicao, String novaResposta) {
        if (posicao >= 0 && posicao < quantidade) {
            resposta[posicao] = novaResposta;
        }
    }

    /**
     * @return texto com os tokens recebidos, o aviso de empate e a resposta
     */
    @Override
    public String toString() {
        String resultado = "";
        resultado = resultado + "TOKENS RECEBIDOS PARA RESPOSTA: ";

        for (int i = 0; i < chave; i++) {
            if (i > 0) {
                resultado = resultado + ", ";
            }
            resultado = resultado + validas[i];
        }

        if (!avisoEmpate.equals("")) {
            resultado = resultado + "\n\n" + avisoEmpate;
        }

        resultado = resultado + "\n\nRESPOSTA DO CHATBOT:\n" + respostaFinal;
        return resultado;
    }
}

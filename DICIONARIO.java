package CHATBOT;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Le o arquivo palavras.txt e valida quais tokens da frase existem nele.
 * Herda de TOKENS.
 * @author Gabriel Scolfaro de Azeredo
 */
public class DICIONARIO extends TOKENS {

    protected String[] palavras;   // palavras do arquivo palavras.txt
    protected String[] validas;    // tokens da frase que existem no dicionario
    protected int qtdeValidas;
    protected int qtdeDicionario;  // -1 se der erro ao abrir o arquivo

    /**
     * Construtor: inicia os vetores vazios.
     */
    public DICIONARIO() {
        palavras = new String[0];
        validas = new String[0];
        qtdeValidas = 0;
        qtdeDicionario = 0;
    }

    /**
     * Le o arquivo palavras.txt em duas passadas: conta as linhas nao vazias
     * e depois guarda as palavras no vetor.
     * @return quantidade de palavras do dicionario, ou -1 se der erro no arquivo
     */
    public int checaPalavras() {
        String nm = "palavras.txt";
        String linha;
        int qtde = 0;

        try {
            BufferedReader arq = new BufferedReader(new FileReader(nm));
            while ((linha = arq.readLine()) != null) {
                if (!linha.equals("")) {
                    qtde++;
                }
            }
            arq.close();

            palavras = new String[qtde];
            arq = new BufferedReader(new FileReader(nm));
            int i = 0;

            while ((linha = arq.readLine()) != null) {
                if (!linha.equals("")) {
                    palavras[i] = linha;
                    i++;
                }
            }
            arq.close();

        } catch (IOException e) {
            palavras = new String[0];
            validas = new String[0];
            qtdeValidas = 0;
            qtdeDicionario = -1;
            return -1;
        }

        qtdeDicionario = qtde;
        return qtde;
    }

    /**
     * Busca sequencial de um token no vetor de palavras do dicionario.
     * @param token palavra a procurar
     * @return true se o token existe no dicionario
     */
    private boolean existeNoDicionario(String token) {
        for (int i = 0; i < palavras.length; i++) {
            if (token.equals(palavras[i])) {
                return true;
            }
        }
        return false;
    }

    /**
     * Guarda no vetor validas os tokens que existem no dicionario.
     * @return texto com os tokens validos, um por linha
     */
    public String validaPalavras() {
        String[] frasePalavras = getPalavras();
        String certas = "";
        validas = new String[getChave()];
        qtdeValidas = 0;

        for (int i = 0; i < getChave(); i++) {
            if (existeNoDicionario(frasePalavras[i])) {
                validas[qtdeValidas] = frasePalavras[i];
                certas = certas + frasePalavras[i] + "\n";
                qtdeValidas++;
            }
        }

        if (certas.equals("")) {
            return "Nenhum token encontrado no dicionario.\n";
        }
        return certas;
    }

    /**
     * @return texto com os tokens que nao existem no dicionario
     */
    public String palavrasNaoEncontradas() {
        String[] frasePalavras = getPalavras();
        String erradas = "";

        for (int i = 0; i < getChave(); i++) {
            if (!existeNoDicionario(frasePalavras[i])) {
                erradas = erradas + frasePalavras[i] + "\n";
            }
        }

        if (erradas.equals("")) {
            return "Todos os tokens foram encontrados.\n";
        }
        return erradas;
    }

    /**
     * Em DICIONARIO, processar separa os tokens, le o dicionario e valida.
     */
    @Override
    public void processar() {
        separarTokens();
        checaPalavras();
        validaPalavras();
    }

    /**
     * @return uma copia dos tokens validos
     */
    public String[] getValidas() {
        String[] copia = new String[qtdeValidas];
        for (int i = 0; i < qtdeValidas; i++) {
            copia[i] = validas[i];
        }
        return copia;
    }

    /**
     * @return quantidade de palavras do dicionario (-1 se houve erro)
     */
    public int getQtdeDicionario() {
        return qtdeDicionario;
    }

    /**
     * @return texto com frase, tokens, tokens validos e nao encontrados
     */
    @Override
    public String toString() {
        String resultado = "";
        resultado = resultado + "Frase: " + frase;
        resultado = resultado + "\nTokens: ";

        for (int i = 0; i < chave; i++) {
            if (i > 0) {
                resultado = resultado + ", ";
            }
            resultado = resultado + palavra[i];
        }

        resultado = resultado + "\nQuantidade de tokens: " + chave;
        resultado = resultado + "\nQuantidade de palavras no dicionario: " + qtdeDicionario;
        resultado = resultado + "\n\nTOKENS VALIDOS:\n" + validaPalavras();
        resultado = resultado + "\nTOKENS NAO ENCONTRADOS:\n" + palavrasNaoEncontradas();
        return resultado;
    }
}

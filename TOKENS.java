package CHATBOT;

// FAQ Automatico: resposta instantanea a duvidas frequentes
// (horario de funcionamento, formas de pagamento, trocas e devolucoes).

/**
 * Separa a frase em tokens (palavras em minusculo, sem pontuacao).
 * Herda de MENSAGEM.
 * @author Gabriel Scolfaro de Azeredo
 */
public class TOKENS extends MENSAGEM {

    protected String[] palavra;

    /**
     * Construtor padrao: frase vazia e nenhum token.
     */
    public TOKENS() {
        frase = "";
        palavra = new String[0];
        chave = 0;
    }

    /**
     * Construtor que ja recebe a frase.
     * @param f frase digitada pelo usuario
     */
    public TOKENS(String f) {
        if (f == null) {
            frase = "";
        } else {
            frase = f;
        }
        palavra = new String[0];
        chave = 0;
    }

    /**
     * Sobrescreve setFrase: alem da frase, limpa os tokens anteriores.
     * @param f nova frase
     */
    @Override
    public void setFrase(String f) {
        if (f == null) {
            frase = "";
        } else {
            frase = f;
        }
        palavra = new String[0];
        chave = 0;
    }

    /**
     * @param posicao indice do token
     * @return o token da posicao, ou null se a posicao for invalida
     */
    public String getPalavra(int posicao) {
        if (posicao < 0 || posicao >= chave) {
            return null;
        }
        return palavra[posicao];
    }

    /**
     * @return uma copia do vetor de tokens
     */
    public String[] getPalavras() {
        String[] copia = new String[palavra.length];
        for (int i = 0; i < palavra.length; i++) {
            copia[i] = palavra[i];
        }
        return copia;
    }

    /**
     * Percorre a frase letra por letra. Letras e numeros formam a palavra;
     * qualquer outro caractere (espaco, virgula, ?) termina a palavra.
     * Maiusculas viram minusculas somando 32 ao codigo do caractere.
     */
    public void separarTokens() {
        String[] auxiliar = new String[frase.length()];
        String atual = "";
        int qtde = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if ((c >= 'A' && c <= 'Z')
                    || (c >= 'a' && c <= 'z')
                    || (c >= '0' && c <= '9')) {

                if (c >= 'A' && c <= 'Z') {
                    c = (char) (c + 32); // maiuscula -> minuscula
                }
                atual = atual + c;

            } else if (atual.length() > 0) {
                auxiliar[qtde] = atual;
                qtde++;
                atual = "";
            }
        }

        if (atual.length() > 0) {
            auxiliar[qtde] = atual;
            qtde++;
        }

        palavra = new String[qtde];
        for (int i = 0; i < qtde; i++) {
            palavra[i] = auxiliar[i];
        }
        setChave(qtde);
    }

    /**
     * Em TOKENS, processar apenas separa os tokens.
     */
    @Override
    public void processar() {
        separarTokens();
    }

    /**
     * @return texto com a frase, os tokens e a quantidade de tokens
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
        return resultado;
    }
}

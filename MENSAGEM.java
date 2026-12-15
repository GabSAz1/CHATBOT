package CHATBOT;

/**
 * Classe abstrata base do chatbot.
 * Guarda a frase digitada e a chave (quantidade de tokens) e obriga as
 * classes filhas a implementar o metodo processar().
 * @author Gabriel Scolfaro de Azeredo
 */
public abstract class MENSAGEM {

    protected String frase;
    protected int chave; // quantidade de tokens encontrados na frase

    /**
     * Construtor: inicia a frase vazia e a chave com zero.
     */
    public MENSAGEM() {
        frase = "";
        chave = 0;
    }

    /**
     * Define a frase. Se for null, usa texto vazio. Zera a chave.
     * @param f frase digitada pelo usuario
     */
    public void setFrase(String f) {
        if (f == null) {
            frase = "";
        } else {
            frase = f;
        }
        chave = 0;
    }

    /**
     * @return a frase armazenada
     */
    public String getFrase() {
        return frase;
    }

    /**
     * Define a chave (quantidade de tokens). Valores negativos sao ignorados.
     * @param c nova quantidade de tokens
     */
    public void setChave(int c) {
        if (c >= 0) {
            chave = c;
        }
    }

    /**
     * @return a quantidade de tokens
     */
    public int getChave() {
        return chave;
    }

    /**
     * Metodo abstrato: cada classe filha faz o seu processamento.
     */
    public abstract void processar();
}

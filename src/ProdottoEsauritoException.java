public class ProdottoEsauritoException extends Exception {
    private String prodottoAlternativo;

    public ProdottoEsauritoException(String messaggio, String prodottoAlternativo) {
        super(messaggio);
        this.prodottoAlternativo = prodottoAlternativo;
    }

    public String getProdottoAlternativo() {
        return prodottoAlternativo;
    }
}
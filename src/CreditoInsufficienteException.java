public class CreditoInsufficienteException extends Exception {
    private double importoMancante;

    public CreditoInsufficienteException(String messaggio, double importoMancante) {
        super(messaggio);
        this.importoMancante = importoMancante;
    }

    public double getImportoMancante() {
        return importoMancante;
    }
}
public class Prodotto {
    private String codice;
    private String nome;
    private double prezzo;
    private int quantita;

    public Prodotto(String codice, String nome, double prezzo, int quantita) {
        this.codice = codice;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    public String getCodice() { return codice; }
    public String getNome() { return nome; }
    public double getPrezzo() { return prezzo; }
    public int getQuantita() { return quantita; }

    public void decrementeQuantita() {
        if (quantita > 0) {
            quantita--;
        }
    }
}
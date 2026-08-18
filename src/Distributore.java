import java.util.ArrayList;
import java.util.List;

public class Distributore {
    private List<Prodotto> catalogo;

    public Distributore() {
        this.catalogo = new ArrayList<>();
    }

    public void aggiungiProdotto(Prodotto p) {
        catalogo.add(p);
    }

    private String cercaAlternativa(double prezzoMax) {
        for (Prodotto p : catalogo) {
            if (p.getQuantita() > 0 && p.getPrezzo() <= prezzoMax) {
                return p.getNome() + " (Prezzo: " + p.getPrezzo() + " euro)";
            }
        }
        return "Nessuna alternativa disponibile";
    }

    public void erogaProdotto(String codice, double credito)
            throws ProdottoNonTrovatoException, ProdottoEsauritoException, CreditoInsufficienteException {

        Prodotto selezionato = null;

        for (Prodotto p : catalogo) {
            if (p.getCodice().equalsIgnoreCase(codice)) {
                selezionato = p;
                break;
            }
        }

        if (selezionato == null) {
            throw new ProdottoNonTrovatoException("Codice '" + codice + "' non valido!");
        }

        if (selezionato.getQuantita() <= 0) {
            String alternativa = cercaAlternativa(selezionato.getPrezzo());
            throw new ProdottoEsauritoException("Il prodotto " + selezionato.getNome() + " e' esaurito.", alternativa);
        }

        if (credito < selezionato.getPrezzo()) {
            double mancante = selezionato.getPrezzo() - credito;
            throw new CreditoInsufficienteException("Credito non sufficiente.", mancante);
        }
        
        selezionato.decrementeQuantita();
        double resto = credito - selezionato.getPrezzo();
        System.out.println("-> Erogazione di " + selezionato.getNome() + " completata! Resto: " + String.format("%.2f", resto) + " euro.");
    }
}
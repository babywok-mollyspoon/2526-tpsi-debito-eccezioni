public class Main {
    public static void main(String[] args) {
        Distributore d = new Distributore();

        // Inserimento prodotti di test
        d.aggiungiProdotto(new Prodotto("A1", "Acqua Naturale", 1.00, 5));
        d.aggiungiProdotto(new Prodotto("A2", "Caffe Espresso", 1.20, 0)); // Esaurito
        d.aggiungiProdotto(new Prodotto("A3", "Snack Cioccolato", 2.00, 2));

        System.out.println("=== TEST 1: Acquisto con successo ===");
        testAcquisto(d, "A1", 2.00);

        System.out.println("\n=== TEST 2: Credito insufficiente ===");
        testAcquisto(d, "A3", 1.00);

        System.out.println("\n=== TEST 3: Prodotto esaurito (con suggerimento) ===");
        testAcquisto(d, "A2", 2.00);

        System.out.println("\n=== TEST 4: Prodotto non trovato ===");
        testAcquisto(d, "Z9", 2.00);
    }

    private static void testAcquisto(Distributore d, String codice, double credito) {
        try {
            System.out.println("Tentativo di acquisto codice '" + codice + "' con credito: " + credito + " euro");
            d.erogaProdotto(codice, credito);
        } catch (ProdottoNonTrovatoException e) {
            System.err.println("[ERRORE CODICE] " + e.getMessage());
        } catch (ProdottoEsauritoException e) {
            System.err.println("[ERRORE SCORTE] " + e.getMessage());
            System.out.println("   -> Suggerimento prodotto alternativo: " + e.getProdottoAlternativo());
        } catch (CreditoInsufficienteException e) {
            System.err.println("[ERRORE CREDITO] " + e.getMessage());
            System.out.println("   -> Mancano esattamente: " + String.format("%.2f", e.getImportoMancante()) + " euro per completare l'acquisto.");
        }
    }
}
public class Batteria {
    private int carica;
    private String codice;

    private int totLettureCorrotte;

    private final int MAX_CARICA = 100;
    private final int MIN_CARICA = 0;

    public Batteria(String codice) {
        //this.carica = 100;
        this.codice = codice;
        aggiorna(MAX_CARICA);
    }

    //Overload
    public Batteria(String codice, int caricaIniziale) {
        //this.carica = caricaIniziale;
        this(codice);
        this.codice = codice;
        aggiorna(caricaIniziale);
    }

    /*public void aggiorna(int carica) {
        //Riutilizzo del codice
        if (!(carica >= MIN_CARICA && carica <= MAX_CARICA)) {
            System.out.println("Lettura corrotta: " + carica);
            return;
        }
        this.carica = carica;
    }*/

    public void aggiorna(int carica) {
        //Riutilizzo del codice
        if (!(carica >= MIN_CARICA && carica <= MAX_CARICA)) {
            totLettureCorrotte++;
            throw new IllegalArgumentException("Lettura corrotta: " + carica);
        }
        this.carica = carica;
    }

    public int getCarica() {
        return carica;
    }

    public int getTotLettureCorrotte() {
        return totLettureCorrotte;
    }

    public String getCodice(){
        return codice;
    }
}

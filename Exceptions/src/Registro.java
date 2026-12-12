import java.awt.geom.Area;

public class Registro {

    private final int capacity;
    private String[] codes;
    private int current;

    public Registro(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("La capacità inserita non è valida (" + capacity + ")");
        this.capacity = capacity;
        this.current = 0;
        this.codes = new String[capacity];
    }

    public void registra(String rawCode) {
        if (rawCode == null) throw new IllegalArgumentException("Il codice inserito è nullo.");
        if (codes.length == current) throw new IllegalStateException("Il registro è pieno");
        if (!isValidFormat(rawCode.trim().toUpperCase()))
            throw new IllegalArgumentException(rawCode + " non rispetta il formato richiesto.");
        if (isPresent(rawCode.trim().toUpperCase())) throw new IllegalArgumentException("Il codice è già registrato");

        codes[current++] = rawCode.trim().toUpperCase();
    }

    private boolean isPresent(String codeToCheck) {
        for (int i = 0; i < current; i++) if (codes[i].equals(codeToCheck)) return true;
        return false;
    }

    private boolean isValidFormat(String codeToCheck) {
        //NK-0420 this is valid...
        //we got many different ways to check its validity
        //1) do we have '-' in the code?
        if (codeToCheck.indexOf('-') == -1 || codeToCheck.charAt(2) != '-') return false;
        String[] splitCode = codeToCheck.split("-");

        //2) if so, we check both parts of the code.
        if (splitCode[0].length() != 2) return false;
        for (int i = 0; i < splitCode[0].length(); i++) {
            //This is a nice trick...
            if (splitCode[0].charAt(i) < 'A' || splitCode[0].charAt(i) > 'Z') return false;
        }

        if (splitCode[1].length() != 4) return false;
        for (int i = 0; i < splitCode[1].length(); i++) {
            try {
                Integer.parseInt(String.valueOf(splitCode[1].charAt(i)));
            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }

    public int registraTutti(String[] rawCodes) {
        int registrati = 0;
        for (String rawCode : rawCodes)
            try {
                //Riuso del codice :)
                registra(rawCode);
                registrati++;
            } catch (IllegalArgumentException e) {
                System.out.println("Scartato: " + e.getMessage());
            }

        return registrati;
    }

    public String get(int index) {
        if (index >= codes.length || index < 0 || codes[index] == null)
            throw new IndexOutOfBoundsException("Non c'è alcun codice nella posizione: " + index);
        return codes[index];
    }

    public int getTotalRegisterCodes() {
        return current;
    }
}

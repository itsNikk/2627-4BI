public class Cifrario {

    private final int shift;

    public Cifrario(int shift) {
        if (shift < 1 || shift > 25) throw new IllegalArgumentException("Invalid shift (" + shift + ")");
        this.shift = shift;
    }

    public String cifra(String messaggio) {
        String cyphRes = "";
        for (int i = 0; i < messaggio.length(); i++) {
            char extractedChar = messaggio.charAt(i);
            if (extractedChar >= 'A' && extractedChar <= 'Z')
                extractedChar = (char) ((extractedChar - 'A' + shift) % 26 + 'A');
            cyphRes += extractedChar;
        }
        return cyphRes;
    }

    //Nice, but we could reuse some code ngl :)
    public String decifra(String messaggio) {
        String cyphRes = "";
        for (int i = 0; i < messaggio.length(); i++) {
            char extractedChar = messaggio.charAt(i);
            if (extractedChar >= 'A' && extractedChar <= 'Z')
                extractedChar = (char) ((extractedChar - 'A' + (26 - shift)) % 26 + 'A');
            cyphRes += extractedChar;
        }
        return cyphRes;
    }
}

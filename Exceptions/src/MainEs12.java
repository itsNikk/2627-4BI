public class MainEs12 {
    public static void main(String[] args) {
        try {
            Cifrario cifrario = new Cifrario(0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Cifrario cifrario = new Cifrario(26);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        Cifrario cifrario = new Cifrario(3);
        System.out.println(cifrario.cifra("CIAO"));
        System.out.println(cifrario.cifra("XYZ")); //ABC
        System.out.println(cifrario.cifra("NK-0420 ok!")); //QN-0420 ok!
        System.out.println(cifrario.decifra("ABC")); //QN-0420 ok!
    }
}

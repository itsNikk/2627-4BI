import java.sql.SQLOutput;

public class MainEs11 {
    public static void main(String[] args) {
        Registro registro = new Registro(3);

        registro.registra("  nk-0420 ");
        System.out.println(registro.get(0));

        try {
            registro.registra("NK-0420");
            System.out.println("ACCEPTED");
        } catch (IllegalArgumentException e) {
            System.out.println("rifiutato: " + e.getMessage());

        }
        try {
            registro.registra("NK-0420");
            System.out.println("ACCEPTED");
        } catch (IllegalArgumentException e) {
            System.out.println("rifiutato: " + e.getMessage());
        }

        try {
            registro.registra(null);
            System.out.println("ACCEPTED");
        } catch (IllegalArgumentException e) {
            System.out.println("rifiutato: " + e.getMessage());
        }

        try {
            registro.get(1);
            System.out.println("ACCEPTED");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("REJECTED: " + e.getMessage());
        }


        try {
            System.out.println(registro.registraTutti(new String[]{"ks-1111", "ZZ-99", "KS-1111", "ab-1234"}));
            System.out.println(registro.getTotalRegisterCodes());
            System.out.println("ACCEPTED");
        } catch (Exception e) {
            System.out.println("REJECTED:" + e.getMessage());
        }

        try {
            registro.registra("QQ-0001");
        } catch (IllegalStateException e) {
            System.out.println("REJECTED: " + e.getMessage());
        }

        try {
            new Registro(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("REJECTED: " + e.getMessage());
        }
    }
}

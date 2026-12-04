import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Batteria b1 = new Batteria("NK-0420");
        Batteria b2 = new Batteria("NK-0421");

        //Le stringhe sono array
        System.out.println(b1.getCodice().split("-")[1]);
        String numbers = b1.getCodice().split("-")[1];
        for (int i = 0; i < numbers.length(); i++) {
            System.out.println(numbers.charAt(i));
            //Integer.parseInt(numbers.charAt(i));
        }


        System.exit(0);

        //math.random() => [0,1)
        //(MRandom * (max - min + 1)) + min
        for (int i = 0; i < 100; i++) {
            try {
                b1.aggiorna((int) (Math.random() * 151) - 100);
                b2.aggiorna((int) (Math.random() * 151) - 100);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(b1.getCarica());
            System.out.println(b2.getCarica());
        }

        System.out.println(b1.getTotLettureCorrotte());
        System.out.println(b2.getTotLettureCorrotte());

        try {

            //CTRL+D
            System.out.println(b1.getCarica());
            System.out.println(b2.getCarica());

            b1.aggiorna(65);
            b1.aggiorna(-54);
            System.out.println(b1.getCarica());
            System.out.println(b2.getCarica());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Batteria b1 =
                new Batteria("NK-04h20");
        System.out.println(b1.getCarica());
        Batteria b2 =
                new Batteria("NK-0421");
        System.out.println(b2.getCarica());

        //vettore=array
        System.out.println(b1.getCodice().split("-")[0]);
        String numbers = b1.getCodice().split("-")[1];
        System.out.println(numbers);

        try {
            for (int i = 0; i < numbers.length(); i++) {
                System.out.print(Integer.parseInt(String.valueOf(numbers.charAt(i))));
            }
        } catch (NumberFormatException _) {
            System.out.println("Il codice della batteria "+ b1.getCodice()+ " è errato");
        }

        /*
        for (int i = 0; i < 10; i++) {
            try {
                //Math.random() -> [0,1) in R
                //(TYPE) op.di cast esplicito
                b2.aggiorna((int) (Math.random() * (100 - (-40)) - 40));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            //Math.random() -> [0,1) in R
            //(TYPE) op.di cast esplicito
            for (int i = 0; i < 10; i++) {
                b2.aggiorna((int) (Math.random() * (100 - (-40)) - 40));
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
         */
    }
}

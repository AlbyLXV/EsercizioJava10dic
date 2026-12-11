package dic10;

import java.util.Scanner;

public class CellulareTest {

    public static void main(String args[]) {

        Scanner inputNumeri = new Scanner(System.in);
        Scanner inputTesto = new Scanner(System.in);

        Cellulare mioCellulare = new Cellulare();
        int scelta = 0;

        do {
            System.out.println("\n1 Ricarica");
            System.out.println("2 Imposta tariffa");
            System.out.println("3 Chiama");
            System.out.println("4 Credito");
            System.out.println("5 Contatore chiamate");
            System.out.println("6 Azzera chiamate");
            System.out.println("7 Spegni");
            System.out.print("Scegli un'operazione: ");
            scelta = inputNumeri.nextInt();

            switch (scelta) {
                case 1:
                    System.out.print("Inserisci importo ricarica (5, 10 o 25): ");
                    int importo = inputNumeri.nextInt();
                    mioCellulare.ricarica(importo);
                    break;
                case 2:
                    System.out.print("Inserisci tariffa in centesimi/minuto: ");
                    double tariffa = inputNumeri.nextDouble();
                    mioCellulare.impostaTariffa(tariffa);
                    break;
                case 3:
                    boolean puoChiamare = mioCellulare.verificaCreditoETariffa();
                    if (puoChiamare) {
                        System.out.print("Digita il numero da comporre: ");
                        String numero = inputTesto.nextLine();
                        System.out.print("Digita i minuti di durata desiderati: ");
                        int minuti = inputNumeri.nextInt();
                        mioCellulare.chiama(numero, minuti);
                    }
                    break;
                case 4:
                    mioCellulare.visualizzaCredito();
                    break;
                case 5:
                    mioCellulare.visualizzaChiamate();
                    break;
                case 6:
                    mioCellulare.azzeraChiamate();
                    break;
                case 7:
                    System.out.println("Spegnimento cellulare...");
                    break;
                default:
                    System.out.println("Scelta non valida!");
            } // fine dello switch

        } while (scelta != 7);

        System.exit(0);

    }

}
package dic10;

public class Cellulare {

    private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    public void ricarica(int importo) {
        if (importo == 5) {
            creditoDisponibile += importo;
            System.out.println("SMS: Ricarica di 5 euro effettuata. Credito attuale: " + creditoDisponibile + " euro.");
        } else if (importo == 10) {
            creditoDisponibile += importo;
            System.out.println("SMS: Ricarica di 10 euro effettuata. Credito attuale: " + creditoDisponibile + " euro.");
        } else if (importo == 25) {
            creditoDisponibile += importo;
            System.out.println("SMS: Ricarica di 25 euro effettuata. Credito attuale: " + creditoDisponibile + " euro.");
        } else {
            System.out.println("Importo non valido! Puoi ricaricare solo 5, 10 o 25 euro.");
        }
    }

    public void impostaTariffa(double centesimiAlMinuto) {
        if (centesimiAlMinuto > 0) {
            tariffa = centesimiAlMinuto / 100.0;
            System.out.println("SMS: Tariffa impostata a " + centesimiAlMinuto + " centesimi/minuto.");
        } else {
            System.out.println("Tariffa non valida!");
        }
    }

    public boolean verificaCreditoETariffa() {
        boolean valido = true;

        if (creditoDisponibile <= 0) {
            System.out.println("SMS: Credito insufficiente! Ricarica per chiamare.");
            valido = false;
        }
        if (tariffa <= 0) {
            System.out.println("Nessuna tariffa attiva! Imposta prima una tariffa.");
            valido = false;
        }

        return valido;
    }

    public void chiama(String numero, int minuti) {
        if (minuti <= 0) {
            System.out.println("Durata chiamata non valida!");
        } else {
            double costoChiamata = minuti * tariffa;
            chiamateEffettuate++;

            if (costoChiamata <= creditoDisponibile) {
                creditoDisponibile = creditoDisponibile - costoChiamata;
                System.out.println("Chiamata al numero " + numero + " di " + minuti + " minuti terminata.");
                System.out.println("SMS: Costo chiamata " + costoChiamata + " euro. Credito residuo: " + creditoDisponibile + " euro.");
            } else {
                creditoDisponibile = 0.0;
                System.out.println("SMS: Credito esaurito! La chiamata al numero " + numero + " e' stata interrotta.");
                System.out.println("SMS: Credito residuo: 0.0 euro.");
            }
        }
    }

    public void visualizzaCredito() {
        System.out.println("Credito disponibile: " + creditoDisponibile + " euro.");
    }

    public void visualizzaChiamate() {
        System.out.println("Chiamate effettuate: " + chiamateEffettuate);
    }

    public void azzeraChiamate() {
        chiamateEffettuate = 0;
        System.out.println("Conferma: il contatore delle chiamate effettuate e' stato azzerato.");
    }

}
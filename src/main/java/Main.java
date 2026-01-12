import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Kurs przykładowy
        double kurs = 4.50;

        System.out.println("1 - PLN na EUR");
        System.out.println("2 - EUR na PLN");
        System.out.print("Wybierz opcję: ");
        int wybor = scanner.nextInt();

        System.out.print("Podaj kwotę: ");
        double kwota = scanner.nextDouble();

        if (wybor == 1) {
            double eur = kwota / kurs;
            System.out.println("Kwota w EUR: " + eur);
        }
        else if (wybor == 2) {
            double pln = kwota * kurs;
            System.out.println("Kwota w PLN: " + pln);
        }
        else {
            System.out.println("Błędny wybór");
        }

        scanner.close();
    }
}



/*






*/

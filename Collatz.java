import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez un nombre de départ : ");
        long n = sc.nextLong();

        int etapes = 0;
        System.out.print("Suite : " + n);

        while (n != 1) {
            if (n % 2 == 0)
                n /= 2;
            else
                n = 3 * n + 1;
            System.out.print(" → " + n);
            etapes++;
        }

        System.out.println("\nNombre d'étapes : " + etapes);

        sc.close();
    }
}
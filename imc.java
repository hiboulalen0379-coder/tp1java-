import java.util.Scanner;

public class imc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez votre masse (kg) : ");
        double masse = sc.nextDouble();

        System.out.print("Entrez votre taille (m) : ");
        double taille = sc.nextDouble();

        double imc = masse / (taille * taille);
        System.out.printf("Votre IMC est : %.2f%n", imc);

        sc.close();
    }
}
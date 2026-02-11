import java.util.Scanner;

public class Calculateur {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        double prixHT;
        int quantite;
        double remise;
        final double TVA = 0.20;


        System.out.print("Entrez le prix HT : ");
        prixHT = sc.nextDouble();

        System.out.print("Entrez la quantité : ");
        quantite = sc.nextInt();

        System.out.print("Entrez le pourcentage de remise (ex: 0.10 pour 10%) : ");
        remise = sc.nextDouble();


        double totalHT = prixHT * quantite;
        double montantTVA = totalHT * TVA;
        double prixTTC = totalHT + montantTVA;
        double prixFinal = prixTTC - (prixTTC * remise);


        System.out.println("\n--- RESULTATS ---");
        System.out.println("Prix HT : " + prixHT + " XOF");
        System.out.println("Quantité : " + quantite);
        System.out.println("TVA (20%) : " + montantTVA + " XOF");
        System.out.println("Prix Total ht : " + prixTTC + " XOF");
        System.out.println("Remise appliquée : Oui (" + (remise * 100) + "%)");
        System.out.println("Prix final : " + Math.round(prixFinal) + " XOF");

        sc.close();
    }
}

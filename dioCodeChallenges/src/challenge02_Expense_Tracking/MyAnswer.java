//Implementation Time:  ≈10 min
//Debugging Time: ≈5min, I forgot to explicitly declare some variable datatypes 
package challenge02_Expense_Tracking;

import java.util.Locale;
import java.util.Scanner;

public class MyAnswer {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        int purchaseCount = scanner.nextInt();

        if (purchaseCount == 0) {
            System.out.println("Nenhuma compra registrada.");
        } else {
            double totalSpent = 0.0;

            // TODO: Leia os valores das compras e calcule a média
            //Loop para a somatória
            for (int i = 0; i < purchaseCount; i++) {
              totalSpent = totalSpent + scanner.nextDouble();
            }
            
            //média
            
            double average = totalSpent/purchaseCount;
            
            System.out.printf("%.2f%n", totalSpent);
            System.out.printf("%.2f%n", average); // TODO: Imprima a média
        }

        scanner.close();
    }
}

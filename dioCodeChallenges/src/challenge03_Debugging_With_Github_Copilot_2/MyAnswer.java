//Implementation Time:  ≈15 min
//I asked an AI to see how I could print the second decimal place even though it was a zero. (The code didn't pass the pre-tests because of it.
package challenge03_Debugging_With_Github_Copilot_2;

import java.util.Scanner;

public class MyAnswer {	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double itemsValue = scanner.nextDouble();
        double shipping = scanner.nextDouble();
        boolean firstPurchase = scanner.nextBoolean();

        double discount = 0;

        if (firstPurchase == true) {
            discount = itemsValue * 0.05;
        }

        double discountedValue = itemsValue - discount;

        if (itemsValue >= 200.0) {
            shipping = 0;
        }

        double finalValue = discountedValue + shipping;

        System.out.println(String.format("%.2f", finalValue));

        scanner.close();
    }
}

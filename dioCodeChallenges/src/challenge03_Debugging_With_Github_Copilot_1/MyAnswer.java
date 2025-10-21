//Implementation Time:  ≈10 min
//Debugging Time: not relevant, debugging is the main task of this and the next challenge.
package challenge03_Debugging_With_Github_Copilot_1;

import java.util.Scanner;

public class MyAnswer {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double productsValue = scan.nextDouble();
        scan.nextLine();
        String couponCode = scan.nextLine();
        
        double discount = 0;
        double cashback = 0;

        if (couponCode.equals("DESC10")) {
            discount = productsValue * 0.1;
        }

        double discountedValue = productsValue - discount;

        if (discountedValue >= 150.00){
           cashback = 15.0; 
        }

        double finalValue = discountedValue - cashback;

        System.out.printf("Valor final: R$ %.2f | Cashback: R$ %.2f\n", finalValue, cashback);

        scan.close();
    }
}

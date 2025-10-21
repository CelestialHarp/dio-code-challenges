//Implementation Time:  ≈5 min
//Debugging Time: ≈5min, I didn't realize I wrote "hasPermission" without the camel case.
package challenge01_Acess_Control;

import java.util.Scanner;

public class MyAnswer {
	public class AccessControl {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Entrada de dados do usuário
	        boolean hasPermission = scanner.nextBoolean(); // Lê um valor booleano (true ou false)
	        int age = scanner.nextInt(); // Lê a idade como inteiro

	        // TODO: Verifique condições de acesso
	        //implementei lógica inversa porque fica mais simples e deixa o código com camadas de lógica mais "claras"
	        if (!hasPermission) {
	          System.out.println("Acesso negado");
	        } else if (age < 18) {
	          System.out.println("Idade insuficiente");
	        } else {
	          System.out.println("Acesso permitido");
	        }
	        scanner.close();
	    }
	}
}

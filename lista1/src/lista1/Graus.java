package lista1;
import java.util.Scanner;

public class Graus {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe uma temperatura em Farenheit: ");
		double grausF = in.nextDouble();
		System.out.print("A temperatura informada em graus Celsius: ");
		System.out.print(5*(grausF-32)/9);

		in.close();
	}

}

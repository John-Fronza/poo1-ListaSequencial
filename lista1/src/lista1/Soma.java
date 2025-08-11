package lista1;
import java.util.Scanner;

public class Soma {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe um número: ");
		double num1 = in.nextDouble();
		System.out.print("Informe outro número: ");
		double num2 = in.nextDouble();
		System.out.print("A soma dos números informados é: ");
		System.out.print(num1+num2);
		
		in.close();
	}

}

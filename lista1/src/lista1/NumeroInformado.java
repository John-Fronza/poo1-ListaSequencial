package lista1;
import java.util.Scanner;

public class NumeroInformado {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe um número: ");
		double num = in.nextDouble();
		System.out.print("O número informado foi: " + num);
		
		in.close();
	}

}

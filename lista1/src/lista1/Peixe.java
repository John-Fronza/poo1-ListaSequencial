package lista1;
import java.util.Scanner;

public class Peixe {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe quantos quilos de pexe foram pescados: ");
		double peso = in.nextDouble();
		
		if (peso>50) {	
			double excesso = peso-50;
			double multa = excesso*4;
			System.out.print("Peso excedente: ");
			System.out.println(excesso);
			System.out.print("Multa: ");
			System.out.print(multa);
		} else {
			System.out.print("Peso excedente: ");
			System.out.println("ZERO");
			System.out.print("Multa: ");
			System.out.print("ZERO");
		}
		
		in.close();
	}

}

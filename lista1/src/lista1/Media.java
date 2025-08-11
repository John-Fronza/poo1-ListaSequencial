package lista1;
import java.util.Scanner;

public class Media {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe uma nota: ");
		double nota1 = in.nextDouble();
		System.out.print("Informe uma nota: ");
		double nota2 = in.nextDouble();
		System.out.print("Informe uma nota: ");
		double nota3 = in.nextDouble();
		System.out.print("Informe uma nota: ");
		double nota4 = in.nextDouble();
		System.out.print("A média das notas informadas é: ");
		System.out.print((nota1+nota2+nota3+nota4)/4);
		
		in.close();
	}

}

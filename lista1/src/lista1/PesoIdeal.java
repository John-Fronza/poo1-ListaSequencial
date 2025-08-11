package lista1;
import java.util.Scanner;

public class PesoIdeal {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe a sua altura: ");
		double altura = in.nextDouble();
		System.out.print("Seu peso ideal: ");
		System.out.print((72.7*altura)-58);

		in.close();
	}

}

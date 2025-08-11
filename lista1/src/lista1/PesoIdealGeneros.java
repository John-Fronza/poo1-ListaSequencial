package lista1;
import java.util.Scanner;

public class PesoIdealGeneros {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe seu gênero M/F: ");
		String genero = in.nextLine();
		
		if (genero.equalsIgnoreCase("m") || genero.equalsIgnoreCase("f")) {
			System.out.print("Informe a sua altura: ");
			double altura = in.nextDouble();
			System.out.print("Seu peso ideal: ");
			if (genero.equalsIgnoreCase("m")) {
				System.out.print((72.7*altura)-58);
			} else {
				System.out.print((62.1*altura)-44.7);
			}
		} else {
			System.out.print("Gênero inválido");
		}
		
		in.close();
	}

}

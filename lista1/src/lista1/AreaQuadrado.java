package lista1;
import java.util.Scanner;

public class AreaQuadrado {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe a aresta de um quadrado: ");
		double aresta = in.nextDouble();
		System.out.print("Área do quadrado: ");
		System.out.print(aresta*aresta);

		in.close();
	}

}

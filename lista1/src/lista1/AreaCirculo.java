package lista1;
import java.util.Scanner;

public class AreaCirculo {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe o raio de um circulo: ");
		double raio = in.nextDouble();
		System.out.print("Área do circulo: ");
		System.out.print(3.14*(raio*raio));

		in.close();
	}

}

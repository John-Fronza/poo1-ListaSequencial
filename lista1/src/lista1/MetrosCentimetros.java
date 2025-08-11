package lista1;
import java.util.Scanner;

public class MetrosCentimetros {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe uma medida em metros: ");
		double cm = in.nextDouble();
		System.out.print("A medida informada em centimetros: ");
		System.out.print(cm*100);

		in.close();
	}

}

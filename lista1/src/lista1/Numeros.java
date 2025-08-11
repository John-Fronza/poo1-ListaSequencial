package lista1;
import java.util.Scanner;

public class Numeros {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe um número inteiro: ");
		int num1 = in.nextInt();
		System.out.print("Informe outro número inteiro: ");
		int num2 = in.nextInt();
		System.out.print("Informe um número real: ");
		float num3 = in.nextFloat();
		System.out.print("o produto do dobro do primeiro com metade do segundo: ");
		System.out.println((num1*2)*(num2/2));
		System.out.print("a soma do triplo do primeiro com o terceiro: ");
		System.out.println((num1*3)+num3);
		System.out.print("o terceiro elevado ao cubo: ");
		System.out.println(num3*num3*num3);

		in.close();
	}

}

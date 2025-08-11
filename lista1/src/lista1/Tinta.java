package lista1;
import java.util.Scanner;

public class Tinta {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe a área que vai ser pintada: ");
		double area = in.nextDouble();
		double litros = area/3;
		double latas = Math.ceil(litros/18);
		double custo = latas*80;
		
		System.out.print("Quantidade de latas a serem compradas: ");
		System.out.println(latas);
		System.out.print("Preço total das latas: ");
		System.out.print(custo);
		
		in.close();
	}

}

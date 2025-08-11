package lista1;
import java.util.Scanner;

public class Tinta2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe a área que vai ser pintada: ");
		double area = in.nextDouble();
		double litros = area/6;
		double latas = Math.ceil(litros/18);
		double custolatas = latas*80;
		double galoes = Math.ceil(litros/3.6);
		double custogaloes = galoes*25;
		
		System.out.print("Quantidade de latas a serem compradas: ");
		System.out.println(latas);
		System.out.print("Preço total das latas: ");
		System.out.println(custolatas);
		System.out.print("Quantidade de galões a serem compradas: ");
		System.out.println(galoes);
		System.out.print("Preço total das galões: ");
		System.out.print(custogaloes);
		
		in.close();
	}

}

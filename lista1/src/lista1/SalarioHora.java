package lista1;
import java.util.Scanner;

public class SalarioHora {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe o quanto você ganha por hora: ");
		double salariohora = in.nextDouble();
		System.out.print("Informe quantas horas você trabalha por mês: ");
		double horas = in.nextDouble();
		System.out.print("Salário total do mês: ");
		System.out.print(salariohora*horas);

		in.close();
	}

}

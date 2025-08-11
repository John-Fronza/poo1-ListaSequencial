package lista1;
import java.util.Scanner;

public class SalarioDesconto {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		System.out.print("Informe o quanto você ganha por hora: ");
		double salariohora = in.nextDouble();
		System.out.print("Informe quantas horas você trabalha por mês: ");
		double horas = in.nextDouble();
		
		double salariobruto = salariohora*horas;
		System.out.print("Salário bruto: ");
		System.out.println(salariobruto);
		
		double ir = salariobruto*0.11;
		System.out.print("IR: ");
		System.out.println(ir);
		
		double inss = salariobruto*0.08;
		System.out.print("INSS: ");
		System.out.println(inss);
		
		double sindicato = salariobruto*0.05;
		System.out.print("Sindicato: ");
		System.out.println(sindicato);
		
		double salarioliquido = salariobruto-ir-inss-sindicato;
		System.out.print("Salario Liquido: ");
		System.out.println(salarioliquido);

		in.close();
	}

}

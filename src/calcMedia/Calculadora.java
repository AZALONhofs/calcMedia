package calcMedia;

import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		for (int i = 1; i <=3; i++) {
			
			System.out.println("Insira o aluno: ");
			String nome = scanner.nextLine();
			
			System.out.println("Digite a primeira nota: ");
			double n1 = scanner.nextDouble();
			
			System.out.println("Digite a segunda nota: ");
			double n2 = scanner.nextDouble();
			
			System.out.println("Digite a terceira nota: ");
			double n3 = scanner.nextDouble();
			
			scanner.nextLine();
			
			double media = calcularMedia(n1, n2, n3);
		    String status = verificarAprovacao(media);
		    
		    exibirResultado(nome, media, status);
		} 
		scanner.close();
	}
	
	public static double calcularMedia(double n1, double n2, double n3) {
		return (n1 + n2 + n3) / 3;
	}
	
	public static String verificarAprovacao(double media) {
		if (media >= 70 ) { 
			return "Aprovado";
		} else  {
			return "Reprovado";
		}	
	}
	
	public static void exibirResultado(String nome,  double media, String status) {
		System.out.println("nome: " + nome);
		System.out.println("media: " + String.format("%.2f", media));
		System.out.println("status: " + status);
	}
}

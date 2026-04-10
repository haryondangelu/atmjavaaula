package fag;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class exerc1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	
			double notas[] = new double[5];
			for(int i = 0; i < 5; i++) {
				System.out.println("Digite da nota " + (i + 1) + ": ");
				notas[i] = scanner.nextDouble();   
			}
			double soma = 0;
			for(int i = 0; i < 5; i++) {
				soma += notas[i];
			}
			double media = soma / 5;
			System.out.println("Media: " + media);
	
	double maior = notas[0];
	double menor = notas[0];
	
		for(int i = 0; i < 5; i++) {
			if(notas[i] > maior) {
				maior = notas[i];
			}
			if(notas[i] < menor) {
				menor = notas[i];
			}
		}
		int acimaMedia = 0;
		
		for(int i = 0; i <5; i++) {
			if(notas[i] > media) {
				acimaMedia++;
			}
		}
		System.out.println("Alunos a cima da media: " + acimaMedia);
		System.out.println("Maior nota: " + maior);
		System.out.println("Menor nota: " + menor);
}

}
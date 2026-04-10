package fag;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class exerc2 {
		public static void main(String[] args){
			String[] nomes = {"joao","maria","pedro"};
				Scanner scanner = new Scanner(System.in);
					System.out.println("Entre com um dos nomes: ");
						String busca = scanner.nextLine();
			int posicao = -1;
			for(int i = 0; i < nomes.length; i++) {
				if(nomes[i].equals(busca)) {
					posicao = i;
				}
			}
			if(posicao != -1) {
	        System.out.println("Nome encontrado na posicao: " + posicao);
			} else {
				System.out.println("Nome não encontrado");
			}
		
	}

}


package fag;
import java.util.Scanner;
public class Principal {
	static double saldo = 0;
	static double totalSaque = 0;
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
	
		    int senhaCorreta = 1234;
	        int senhaDigitada;
	        int tentativas = 0;
	        boolean acessoLiberado = false;

	        while (tentativas < 3) {
	            System.out.println("Digite a senha:");
	            senhaDigitada = scanner.nextInt();

	            if (senhaDigitada == senhaCorreta) {
	                acessoLiberado = true;
	                break;
	            } else {
	                tentativas++;
	                System.out.println("Senha incorreta!");
	            }
	        }

	        if (!acessoLiberado) {
	            System.out.println("Limite de tentativas atingido. Finalizando.");
	            return;
	        }

	        System.out.println("Acesso liberado!");
		int teste = 0;
		while(teste != 4)	
	{
		System.out.println("Selecione uma opcao\n 1 consultar saldo\n 2 depositar\n 3 sacar dinheiro \n 4 Sair");
		teste = scanner.nextInt();
		switch (teste) {
	    case 1:
	        consultarSaldo();
	        break;

	    case 2:
	        depositarDinheiro();
	        break;

	    case 3:
	        sacarDinheiro();
	        break;

	    case 4:
	        System.out.println("Adeus, volte sempre");
	        break;

	    default:
	        System.out.println("Opcao invalida");	}
	}
	 scanner.close();
	}
	public static void consultarSaldo()
	{
		System.out.printf("Saldo total da conta: R$ %.2f\n", saldo);
	}
	public static void depositarDinheiro()
	{
		System.out.println("Quantidade que deseja depositar:");
		double deposito = scanner.nextDouble();
		scanner.nextLine();
		if(deposito > 0) {
		saldo += deposito;
		System.out.printf("Valor de: R$ %.2f depositado a conta com sucesso.\n", deposito);
		}
		else {
			System.out.println("deposito invalido");
		}
			
	}
	public static void sacarDinheiro()
	{
		System.out.printf("Total de saque diario disponivel: R$ %.2f\n", (500 - totalSaque));
		System.out.println("Quantidade que deseja sacar:");
		double sacar = scanner.nextDouble();
		scanner.nextLine();
		if(totalSaque + sacar > 500) {
			System.out.println("Limite diario atingido");

		}
		else {
			if(sacar > 0 && sacar <= saldo ) {
			saldo -= sacar;
			totalSaque += sacar;
			System.out.printf("Valor de: R$ %.2f saqueado da conta com sucesso.\n", sacar);
			}
			else if (sacar > 0 && sacar > saldo) {
				System.out.println("Saldo insuficiente");
				
			}
			else {
				System.out.println("saque invalido");
			}
		}
	}
}

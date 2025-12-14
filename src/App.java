import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Conta conta;

		System.out.println("### Bem-vindo ao Banco Java ###");

		System.out.print("Digite o saldo inicial para criar sua conta: R$ ");
		double saldoInicial = scanner.nextDouble();
		conta = new Conta(saldoInicial);

		int opcao;

		menu();

		do {
			System.out.print("Digite a próxima opção (ou 0 para sair): ");
			if (scanner.hasNextInt()) {
				opcao = scanner.nextInt();
				scanner.nextLine();
			} else {
				System.out.println("Opção inválida! Por favor, digite um número.");
				scanner.nextLine();
				opcao = -1;
			}

			switch (opcao) {
				case 1:
					System.out.printf("\nSaldo atual: R$ %.2f\n", conta.getSaldo());
					break;
				case 2:
					System.out.printf("\nLimite total de Cheque Especial: R$ %.2f\n", conta.getChequeEspecial());
					if (conta.isUsandoChequeEspecial()) {
						System.out.println("ATENÇÃO: Você está usando o Cheque Especial!");
					} else {
						System.out.println("Status: Cheque Especial não utilizado.");
					}
					break;
				case 3:
					System.out.print("Digite o valor para depósito: R$ ");
					double quantidadeDeposito = scanner.nextDouble();
					scanner.nextLine();
					conta.depositar(quantidadeDeposito);

					break;
				case 4:
					System.out.print("Digite o valor para saque: R$ ");
					double quantidadeSaque = scanner.nextDouble();
					scanner.nextLine();
					conta.sacar(quantidadeSaque);

					break;
				case 5:
					System.out.print("Digite o valor do boleto: R$ ");
					double valorBoleto = scanner.nextDouble();
					scanner.nextLine();

					System.out.print("Digite o código do boleto: ");
					String codigoBoleto = scanner.next();
					scanner.nextLine();
					conta.pagarBoleto(codigoBoleto, valorBoleto);

					break;
				case 6:
					conta.limiteChqueEspecial();
					System.out.println("Taxa do Cheque Especial aplicada, se aplicável.");
					System.out.printf("Novo saldo: R$ %.2f\n", conta.getSaldo());
					break;

				case 7:
					menu();
					break;
				case 0:
					System.out.println("Até logo.");
					break;
				default:
					if (opcao != -1) {
						System.out.println("Opção não reconhecida. Tente novamente.");
					}
			}
		} while (opcao != 0);

		scanner.close();
	}

	private static void menu() {
		System.out.println("\n--- MENU DE OPERAÇÕES ---");
		System.out.println("1. Consultar Saldo");
		System.out.println("2. Consultar Cheque Especial (Limite e Uso)");
		System.out.println("3. Depositar Dinheiro");
		System.out.println("4. Sacar Dinheiro");
		System.out.println("5. Pagar Boleto");
		System.out.println("6. Aplicar Taxa do Cheque Especial (Fim do mês)");
		System.out.println("7. Exibir o menu novamente");
		System.out.println("0. Sair");
	}
}
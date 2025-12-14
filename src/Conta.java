public class Conta {
	private double saldo;
	private double chequeEspecial;

	Conta(double saldo) {
		if (saldo < 500) {
			this.chequeEspecial = 50;
		} else {
			this.chequeEspecial = saldo * 0.5;
		}
		this.saldo = saldo;
	}

	public double getSaldo() {
		return saldo;
	}

	public void depositar(double quantidade) {
		this.saldo += quantidade;
	}

	public void sacar(double quantidade) {
		if ((saldo + chequeEspecial) < quantidade) {
			System.out.println("Você não possui saldo o suficiente");
			return;
		}

		this.saldo -= quantidade;
	}

	public void pagarBoleto(String codigo, double valor) {
		if ((saldo + chequeEspecial) < valor) {
			System.out.println("Você não possui saldo suficiente");
			return;
		}
		System.out.println("Boleto pago com sucesso");
		this.saldo -= valor;
	}

	public boolean isUsandoChequeEspecial() {
		if (saldo < 0) {
			return true;
		}
		return false;
	}

	public double getChequeEspecial() {
		return chequeEspecial;
	}

	public void limiteChqueEspecial() {
		if (saldo < 0) {

			double taxa = Math.abs(this.saldo) * 0.20;

			this.saldo -= taxa;
		}
	}
}

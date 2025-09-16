package strategy;

//Estratégia pra pagamentos com oleto.

public class BoletoPay implements PaymentStrategy{
	@Override
	public void pay(double quantia) {
		System.out.println("Usuario decide mudar para Boleto:");
		System.out.println("Gerando Boleto no valor de R$" + quantia + ".");
	}
}

package strategy;

//Estratégia pra pagamentos com Cartão de Crédito.

public class CardPay implements PaymentStrategy{
	@Override
    public void pay(double quantia) {
        System.out.println("Usuario escolhe pagar com cartão:");
        System.out.println("Pagando R$" + quantia + " com Cartão de Crédito.");
    }
}

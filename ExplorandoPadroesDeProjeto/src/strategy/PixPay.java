package strategy;

//Estratégia pra pagamentos com Pix.

public class PixPay implements PaymentStrategy{
	@Override
    public void pay(double quantia) {
        System.out.println("Usuario agora quer pagar via Pix:");
        System.out.println("Pagando R$" + quantia + " via Pix.");
    }
}

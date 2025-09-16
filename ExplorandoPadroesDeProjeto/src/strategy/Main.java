package strategy;

public class Main {
    public static void main(String[] args) {
    	System.out.println("Aplicação em Java que implementa um padrão de projeto comportamental.\n O padrão escolhido foi o Strategy.");
    	System.out.println("A aplicação consiste em:\n Um sistema de compras que precisa oferecer várias formas de pagamento:Cartão, Pix, Boleto");

    	System.out.println("\n--------------------------------------------------");
        //Usuario escolhe pagar com cartão
        PaymentContext pagamento = new PaymentContext(new CardPay());
        pagamento.executePayment(100);

    	System.out.println("\n--------------------------------------------------");
        // Usuario agora quer pagar via Pix
        pagamento.setPaymentStrategy(new PixPay());
        pagamento.executePayment(50);
        
    	System.out.println("\n--------------------------------------------------");
        // Usuario decide mudar para Boleto
        pagamento.setPaymentStrategy(new BoletoPay());
        pagamento.executePayment(75);
    }
}


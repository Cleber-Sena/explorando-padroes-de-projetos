package strategy;

//Classe Context que usa a estratégia de pagamento
public class PaymentContext {
	
	// Atributo que guarda a estratégia escolhida
    private PaymentStrategy paymentStrategy;

    // Construtor para receber a estratégia inicial
    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Set de PaymentStrategy para a troca de estrategia em tempo de execução
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    // Método principal para realizar o pagamento
    public void executePayment(double quantia) {
        paymentStrategy.pay(quantia); 
    }
}

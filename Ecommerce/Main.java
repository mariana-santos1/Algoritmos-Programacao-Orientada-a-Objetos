package Ecommerce;

import java.time.LocalDate;

public class Main {
    
    public static void main(String[] args) {

        Pagamento cartao = new Cartao("Maria", "Pagamento de pedido 01", Pagamento.Status.PENDENTE, 500.00, LocalDate.of(2025, 11, 18), "Maria", "123456789", 123, LocalDate.of(2027, 01, 01));
    }
}
/**
 * Реализация интерфейса счета на оплату.
 */
public class InMemoryInvoiceRepository implements InvoiceRepository {

    @Override
    public void generate(Order order) {
        System.out.println("Generating invoice for order #"
            + order.getId());
    }
}

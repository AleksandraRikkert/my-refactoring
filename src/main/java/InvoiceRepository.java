/**
 * Интерфейс репозитория счета на оплату.
 */
public interface InvoiceRepository {

    /**
     * Генерирует счет на оплату заказа.
     *
     * @param order Заказ.
     */
    void generate(Order order);
}

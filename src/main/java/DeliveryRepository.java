/**
 * Интерфейс доставки.
 */
public interface DeliveryRepository {

    /**
     * Обновление статуса доставки заказа.
     *
     * @param order Заказ.
     */
    void updateStatus(Order order);
}

/**
 * Реализация интерфейса репозитория доставки.
 */
public class InMemoryDeliveryRepository implements DeliveryRepository {

    @Override
    public void updateStatus(Order order) {
        System.out.println("Updating shipping status for order #"
            + order.getId());
    }
}

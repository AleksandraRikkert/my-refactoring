/**
 * Реализация интерфейса склада.
 */
public class InMemoryWarehouseRepository implements WarehouseRepository {

    @Override
    public void updateStock(Order order) {
        System.out.println("Updating inventory for order #"
            + order.getId());
    }
}

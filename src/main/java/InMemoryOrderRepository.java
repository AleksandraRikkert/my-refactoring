import java.util.ArrayList;
import java.util.List;

/**
 * Реализация репозитория, хранящая заказы в памяти.
 */
public class InMemoryOrderRepository implements OrderRepository {

    /**
     * Список заказов.
     */
    private List<Order> orders;

    public InMemoryOrderRepository() {
        this.orders = new ArrayList<>();
    }

    @Override
    public Order insert(Order order) {
        this.orders.add(order);
        return order;
    }

    @Override
    public List<Order> getAll() {
        return this.orders;
    }
}

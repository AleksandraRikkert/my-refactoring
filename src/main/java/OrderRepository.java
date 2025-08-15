import java.util.List;

/**
 * Интерфейс репозитория заказов.
 */
public interface OrderRepository {

    /**
     * Добавляет заказ.
     *
     * @param order Заказ.
     *
     * @return Добавленный заказ.
     */
    Order insert(Order order);

    /**
     * Возвращает все заказы.
     *
     * @return Все заказы.
     */
    List<Order> getAll();
}

/**
 * Интерфейс репозитория склада.
 */
public interface WarehouseRepository {

    /**
     * Обновление запасов на складе.
     *
     * @param order Заказ.
     */
    void updateStock(Order order);
}

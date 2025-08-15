/**
 * Процессор обработки заказов.
 */
public class OrderProcessor {

    private final OrderRepository orderRepository;

    private final ConfirmationSender confirmationSender;

    private final WarehouseRepository warehouseRepository;

    private final InvoiceRepository invoiceRepository;

    private final DeliveryRepository deliveryRepository;

    /**
     *
     * @param orderRepository Репозиторий заказа.
     * @param confirmationSender Отправитель сообщений.
     * @param warehouseRepository Репозиторий склада.
     * @param invoiceRepository Репозиторий счета на оплату.
     * @param deliveryRepository Репозиторий доставки.
     */
    public OrderProcessor(
        OrderRepository orderRepository,
        ConfirmationSender confirmationSender,
        WarehouseRepository warehouseRepository,
        InvoiceRepository invoiceRepository,
        DeliveryRepository deliveryRepository
    ) {
        this.orderRepository = orderRepository;
        this.confirmationSender = confirmationSender;
        this.warehouseRepository = warehouseRepository;
        this.invoiceRepository = invoiceRepository;
        this.deliveryRepository = deliveryRepository;
    }

    /**
     * Выполняет обработку заказов.
     */
    public void orderProcessing() {
        for (Order order : this.orderRepository.getAll()) {
            if (order.getStatus().equals("confirmed")) {
                this.confirmationSender.send(order);
                this.warehouseRepository.updateStock(order);
                this.invoiceRepository.generate(order);
            } else if (order.getStatus().equals("shipped")) {
                this.deliveryRepository.updateStatus(order);
            }
        }
    }
}

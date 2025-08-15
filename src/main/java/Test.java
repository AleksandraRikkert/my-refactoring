public class Test {
    public static void main(String[] args) {
        Order orderOne = new Order(123, "confirmed");
        Order orderTwo = new Order(456, "shipped");

        InMemoryDeliveryRepository inMemoryDeliveryRepository = new InMemoryDeliveryRepository();
        InMemoryInvoiceRepository inMemoryInvoiceRepository = new InMemoryInvoiceRepository();
        InMemoryOrderRepository inMemoryOrderRepository = new InMemoryOrderRepository();
        InMemoryWarehouseRepository inMemoryWarehouseRepository = new InMemoryWarehouseRepository();
        EmailConfirmationSender emailConfirmationSender = new EmailConfirmationSender();

        inMemoryOrderRepository.insert(orderOne);
        inMemoryOrderRepository.insert(orderTwo);

        OrderProcessor orderProcessor = new OrderProcessor(
            inMemoryOrderRepository,
            emailConfirmationSender,
            inMemoryWarehouseRepository,
            inMemoryInvoiceRepository,
            inMemoryDeliveryRepository
        );

        orderProcessor.orderProcessing();
    }
}

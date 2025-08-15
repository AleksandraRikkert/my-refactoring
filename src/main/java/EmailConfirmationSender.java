/**
 * Отправляет сообщения по Email.
 */
public class EmailConfirmationSender implements ConfirmationSender {

    @Override
    public void send(Order order) {
        System.out.println("Sending confirmation email for order #"
            + order.getId());
    }
}

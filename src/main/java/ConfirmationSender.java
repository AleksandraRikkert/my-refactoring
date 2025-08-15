/**
 * Интерфейс отправителя сообщений.
 */
public interface ConfirmationSender {

    /**
     * Отправляет сообщение.
     */
    void send(Order order);
}

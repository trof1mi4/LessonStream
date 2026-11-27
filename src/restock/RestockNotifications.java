package restock;

import java.util.List;

public final class RestockNotifications {
    private RestockNotifications() {
    }

    /**
     * Магазин отправляет каждому подписчику одну сводку о поступивших товарах
     * за пакет событий. Подготовь список адресов для сервиса рассылки.
     *
     * Учитывай только события, где sellableQuantity больше нуля. Убери
     * пробельные символы по краям каждого адреса и приведи его к нижнему
     * регистру. Пропусти пустые строки. Каждый адрес должен встретиться один
     * раз, в порядке первого появления среди подходящих событий.
     */
    public static List<String> findRecipients(List<RestockEvent> events) {
        // Подсказка 1. После filter у тебя ещё поток событий. Через flatMap получи один поток адресов.
        // Подсказка 2. Для нормализации пригодятся map, String.strip и toLowerCase(Locale.ROOT).
        // Подсказка 3. Примени distinct после нормализации, чтобы убрать повторы.
        throw new UnsupportedOperationException("Реализуй метод findRecipients");
    }
}

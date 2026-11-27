package support;

import java.util.List;
import java.util.Map;

public final class SupportReport {
    private SupportReport() {
    }

    /**
     * Руководитель поддержки смотрит на дашборде, сколько обращений ещё
     * нужно обработать в каждой очереди.
     *
     * Посчитай обращения со статусом OPEN или IN_PROGRESS отдельно для каждой
     * очереди. Очереди без таких обращений пропусти. Верни Map, где ключом будет
     * очередь, а значением — количество обращений. Порядок ключей произвольный.
     */
    public static Map<SupportQueue, Long> countOpenTicketsByQueue(List<Ticket> tickets) {
        // Подсказка 1. Оставь нужные статусы с помощью filter.
        // Подсказка 2. В collect передай Collectors.groupingBy. Ключ группы даёт Ticket::queue.
        // Подсказка 3. Вторым аргументом groupingBy передай Collectors.counting().
        throw new UnsupportedOperationException("Реализуй метод countOpenTicketsByQueue");
    }
}

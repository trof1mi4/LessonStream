package pickup;

import java.util.List;

public final class PickupQueue {
    private PickupQueue() {
    }

    /**
     * Панель оператора сети пунктов самовывоза показывает первые limit заказов
     * из очереди на выдачу. На карточке нужны только ID заказа и пункт выдачи.
     *
     * В очередь попадают заказы со статусом READY_FOR_PICKUP. Сначала идут те,
     * что раньше стали готовы к выдаче. При одинаковом времени сравни ID как
     * строки по возрастанию. Время readyAt задано у всех готовых заказов.
     * limit неотрицательный. При limit == 0 верни пустой список.
     */
    public static List<PickupTask> findPickupTasks(List<Order> orders, int limit) {
        // Подсказка 1. Через filter оставь готовые заказы. Затем примени sorted.
        // Подсказка 2. Для двух ключей сортировки пригодятся Comparator.comparing и thenComparing.
        // Подсказка 3. После сортировки возьми первые limit элементов и через map собери карточки.
        throw new UnsupportedOperationException("Реализуй метод findPickupTasks");
    }
}

import billing.OperationStatus;
import billing.OperationType;
import billing.PaymentOperation;
import billing.PaymentSummary;
import mentors.MentorFilters;
import mentors.MentorProfile;
import mentors.MentorSearch;
import pickup.Order;
import pickup.OrderStatus;
import pickup.PickupQueue;
import pickup.PickupTask;
import restock.RestockEvent;
import restock.RestockNotifications;
import support.SupportQueue;
import support.SupportReport;
import support.Ticket;
import support.TicketStatus;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

public class Main {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        checkMentors();
        checkPickup();
        checkRestock();
        checkSupport();
        checkBilling();

        System.out.printf("%nВсего: %d. Прошло: %d. Ошибок: %d.%n", passed + failed, passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void checkMentors() {
        System.out.println("\n1. Поиск наставников");
        var nina = new MentorProfile("Нина", "Романова", "BrightSoft", "Java-разработчик", 8,
                Set.of(DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY), List.of("Java", "SQL"));
        var anton = new MentorProfile("Антон", "Орлов", "BrightSoft", "Инженер", 5,
                Set.of(DayOfWeek.SATURDAY), List.of("SQL", "Git", "Java"));
        var vera = new MentorProfile("Вера", "Сафина", "BrightSoft", "Java-разработчик", 4,
                Set.of(DayOfWeek.WEDNESDAY), List.of("Java", "SQL"));
        var pavel = new MentorProfile("Павел", "Власов", "CloudLab", "Тимлид", 10,
                Set.of(DayOfWeek.WEDNESDAY), List.of("Java", "SQL"));
        var dina = new MentorProfile("Дина", "Юдина", "BrightSoft", "Инженер", 7,
                Set.of(DayOfWeek.TUESDAY), List.of("Java", "SQL"));
        var oleg = new MentorProfile("Олег", "Белов", "BrightSoft", "Инженер", 6,
                Set.of(DayOfWeek.SATURDAY), List.of("Java", "Git"));
        var profiles = List.of(nina, vera, pavel, dina, anton, oleg);
        var allFilters = new MentorFilters("  brightsoft  ", 5,
                Set.of(DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY), Set.of("Java", "SQL"));

        check("Все фильтры, стаж на границе и исходный порядок", List.of(nina, anton),
                () -> MentorSearch.findMentors(profiles, allFilters));
        check("Пробельная компания и остальные фильтры отключены", profiles,
                () -> MentorSearch.findMentors(profiles, new MentorFilters("  ", null, Set.of(), Set.of())));
        check("По части названия компании совпадений нет", List.of(),
                () -> MentorSearch.findMentors(profiles, new MentorFilters("Bright", null, Set.of(), Set.of())));
        check("Регистр названия навыка имеет значение", List.of(),
                () -> MentorSearch.findMentors(profiles, new MentorFilters(null, null, Set.of(), Set.of("java"))));
        check("Включён только фильтр по стажу", List.of(nina, pavel),
                () -> MentorSearch.findMentors(profiles, new MentorFilters(null, 8, Set.of(), Set.of())));
        check("Пустой каталог", List.of(),
                () -> MentorSearch.findMentors(List.of(), allFilters));
    }

    private static void checkPickup() {
        System.out.println("\n2. Очередь самовывоза");
        var opening = LocalDateTime.of(2026, 4, 16, 9, 0);
        var late = new Order("P-01", "Центр", OrderStatus.READY_FOR_PICKUP, opening.plusHours(1));
        var packing = new Order("P-90", "Север", OrderStatus.PACKING, null);
        var secondAtSameTime = new Order("P-2", "Центр", OrderStatus.READY_FOR_PICKUP, opening.plusMinutes(15));
        var handedOver = new Order("P-89", "Юг", OrderStatus.HANDED_OVER, opening.minusHours(1));
        var firstAtSameTime = new Order("P-10", "Юг", OrderStatus.READY_FOR_PICKUP, opening.plusMinutes(15));
        var oldest = new Order("P-94", "Север", OrderStatus.READY_FOR_PICKUP, opening);
        var orders = List.of(late, packing, secondAtSameTime, handedOver, firstAtSameTime, oldest);
        var queue = List.of(new PickupTask("P-94", "Север"), new PickupTask("P-10", "Юг"),
                new PickupTask("P-2", "Центр"), new PickupTask("P-01", "Центр"));

        check("Только готовые заказы, сортировка по времени и строковому ID", queue,
                () -> PickupQueue.findPickupTasks(orders, 20));
        check("Лимит применяется к отсортированной очереди", queue.subList(0, 2),
                () -> PickupQueue.findPickupTasks(orders, 2));
        check("Нулевой лимит", List.of(),
                () -> PickupQueue.findPickupTasks(orders, 0));
        check("Готовых заказов нет", List.of(),
                () -> PickupQueue.findPickupTasks(List.of(packing, handedOver), 5));
        check("Пустой список заказов", List.of(),
                () -> PickupQueue.findPickupTasks(List.of(), 5));
    }

    private static void checkRestock() {
        System.out.println("\n3. Адресаты уведомлений о поступлении");
        var outOfStock = new RestockEvent("MUG-01", 0, List.of("nobody@example.com"));
        var mugs = new RestockEvent("MUG-02", 4, List.of(" Zoya@Example.com  ", "ivan@example.com", "   "));
        var bags = new RestockEvent("BAG-01", 2, List.of(" zoya@example.com", "ANNA@example.com", "IVAN@example.com"));
        var noSubscribers = new RestockEvent("BAG-02", 1, List.of());

        check("Наличие товара, нормализация, уникальность и исходный порядок",
                List.of("zoya@example.com", "ivan@example.com", "anna@example.com"),
                () -> RestockNotifications.findRecipients(List.of(outOfStock, mugs, bags, noSubscribers)));
        check("Товар недоступен для покупки", List.of(),
                () -> RestockNotifications.findRecipients(List.of(outOfStock)));
        check("У доступного товара нет подписчиков", List.of(),
                () -> RestockNotifications.findRecipients(List.of(noSubscribers)));
        check("В списке адресов есть только пустые и пробельные строки", List.of(),
                () -> RestockNotifications.findRecipients(List.of(new RestockEvent("PEN-01", 2, List.of("", " \t ")))));
        check("Пустой пакет событий", List.of(),
                () -> RestockNotifications.findRecipients(List.of()));
    }

    private static void checkSupport() {
        System.out.println("\n4. Отчёт по очередям поддержки");
        var newPayment = new Ticket("T-1", SupportQueue.PAYMENTS, TicketStatus.OPEN);
        var activePayment = new Ticket("T-2", SupportQueue.PAYMENTS, TicketStatus.IN_PROGRESS);
        var newDelivery = new Ticket("T-3", SupportQueue.DELIVERY, TicketStatus.OPEN);
        var resolvedDelivery = new Ticket("T-4", SupportQueue.DELIVERY, TicketStatus.RESOLVED);
        var resolvedAccount = new Ticket("T-5", SupportQueue.ACCOUNT, TicketStatus.RESOLVED);

        check("Подсчёт в двух очередях и пропуск очереди без открытых обращений",
                Map.of(SupportQueue.PAYMENTS, 2L, SupportQueue.DELIVERY, 1L),
                () -> SupportReport.countOpenTicketsByQueue(List.of(
                        newPayment, activePayment, newDelivery, resolvedDelivery, resolvedAccount)));
        check("Обращение в работе тоже учитывается", Map.of(SupportQueue.PAYMENTS, 1L),
                () -> SupportReport.countOpenTicketsByQueue(List.of(activePayment)));
        check("Все обращения закрыты", Map.of(),
                () -> SupportReport.countOpenTicketsByQueue(List.of(resolvedDelivery, resolvedAccount)));
        check("Пустой список обращений", Map.of(),
                () -> SupportReport.countOpenTicketsByQueue(List.of()));
    }

    private static void checkBilling() {
        System.out.println("\n5. Итог оплаты по заказу");
        var payment = new PaymentOperation("O-100", OperationType.PAYMENT, OperationStatus.COMPLETED, 129_900L);
        var refund = new PaymentOperation("O-100", OperationType.REFUND, OperationStatus.COMPLETED, 29_900L);
        var extraPayment = new PaymentOperation("O-100", OperationType.PAYMENT, OperationStatus.COMPLETED, 2_000L);
        var pending = new PaymentOperation("O-100", OperationType.PAYMENT, OperationStatus.PENDING, 55_000L);
        var failedRefund = new PaymentOperation("O-100", OperationType.REFUND, OperationStatus.FAILED, 4_000L);
        var otherOrder = new PaymentOperation("O-1000", OperationType.PAYMENT, OperationStatus.COMPLETED, 65_000L);
        var lowerCaseId = new PaymentOperation("o-100", OperationType.PAYMENT, OperationStatus.COMPLETED, 19_900L);

        check("Оплаты и возвраты только по выбранному заказу, только COMPLETED", 102_000L,
                () -> PaymentSummary.calculateNetPayment(List.of(
                        payment, refund, extraPayment, pending, failedRefund, otherOrder, lowerCaseId), "O-100"));
        check("Полный возврат даёт нулевой итог", 0L,
                () -> PaymentSummary.calculateNetPayment(List.of(payment,
                        new PaymentOperation("O-100", OperationType.REFUND, OperationStatus.COMPLETED, 129_900L)), "O-100"));
        check("Нет завершённых операций по выбранному заказу", 0L,
                () -> PaymentSummary.calculateNetPayment(List.of(pending, failedRefund, otherOrder), "O-100"));
        check("В выгрузке за период есть только возврат", -29_900L,
                () -> PaymentSummary.calculateNetPayment(List.of(refund), "O-100"));
        check("Итог превышает диапазон int", 3_000_000_000L,
                () -> PaymentSummary.calculateNetPayment(List.of(
                        new PaymentOperation("O-100", OperationType.PAYMENT, OperationStatus.COMPLETED, 1_500_000_000L),
                        new PaymentOperation("O-100", OperationType.PAYMENT, OperationStatus.COMPLETED, 1_500_000_000L)), "O-100"));
        check("Пустая выгрузка операций", 0L,
                () -> PaymentSummary.calculateNetPayment(List.of(), "O-100"));
    }

    private static void check(String name, Object expected, Supplier<?> run) {
        Object actual;
        try {
            actual = run.get();
        } catch (RuntimeException | AssertionError error) {
            String message = error.getMessage();
            String details = message == null ? "" : ": " + message;
            printFailure(name, expected, "исключение " + error.getClass().getSimpleName() + details);
            return;
        }

        if (Objects.equals(expected, actual)) {
            passed++;
            System.out.println("[OK] " + name);
        } else {
            printFailure(name, expected, actual);
        }
    }

    private static void printFailure(String name, Object expected, Object actual) {
        failed++;
        System.out.printf("[FAIL] %s%n  Ожидалось: %s%n  Получено:  %s%n", name, expected, actual);
    }
}

package billing;

public record PaymentOperation(
        String orderId,
        OperationType type,
        OperationStatus status,
        long amountKopecks
) {
}

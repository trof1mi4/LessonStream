package pickup;

import java.time.LocalDateTime;

public record Order(String id, String pickupPoint, OrderStatus status, LocalDateTime readyAt) {
}

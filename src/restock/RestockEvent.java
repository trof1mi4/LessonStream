package restock;

import java.util.List;

public record RestockEvent(String sku, int sellableQuantity, List<String> subscriberEmails) {
}

package support;

public record Ticket(String id, SupportQueue queue, TicketStatus status) {
}

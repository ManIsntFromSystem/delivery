package microarch.delivery.core.application.eventhandlers;

import microarch.delivery.core.domain.model.order.events.OrderAssignedDomainEvent;

public interface OrderAssignedDomainEventHandler {
    void handle(OrderAssignedDomainEvent event);
}

package microarch.delivery.core.application.eventhandlers;

import microarch.delivery.core.domain.model.order.events.OrderCompletedDomainEvent;

public interface OrderCompletedDomainEventHandler {
    void handle(OrderCompletedDomainEvent event);
}

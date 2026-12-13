package microarch.delivery.core.application.eventhandlers;

import microarch.delivery.core.domain.model.order.events.OrderAssignedDomainEvent;
import microarch.delivery.core.ports.DomainEventProducer;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class OrderAssignedDomainEventHandlerImpl implements OrderAssignedDomainEventHandler {
    private final DomainEventProducer domainEventProducer;

    public OrderAssignedDomainEventHandlerImpl(DomainEventProducer domainEventProducer) {
        this.domainEventProducer = domainEventProducer;
    }

    @Override
    @EventListener
    public void handle(OrderAssignedDomainEvent event) {
        domainEventProducer.produce(event);
    }
}

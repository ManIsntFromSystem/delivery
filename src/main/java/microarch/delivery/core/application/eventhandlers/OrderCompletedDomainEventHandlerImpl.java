package microarch.delivery.core.application.eventhandlers;

import microarch.delivery.core.domain.model.order.events.OrderCompletedDomainEvent;
import microarch.delivery.core.ports.DomainEventProducer;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class OrderCompletedDomainEventHandlerImpl implements OrderCompletedDomainEventHandler {
    private final DomainEventProducer domainEventProducer;

    public OrderCompletedDomainEventHandlerImpl(DomainEventProducer domainEventProducer) {
        this.domainEventProducer = domainEventProducer;
    }

    @Override
    @EventListener
    public void handle(OrderCompletedDomainEvent event) {
        domainEventProducer.produce(event);
    }
}

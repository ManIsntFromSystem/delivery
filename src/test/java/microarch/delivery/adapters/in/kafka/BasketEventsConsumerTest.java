package microarch.delivery.adapters.in.kafka;

import libs.errs.UnitResult;
import microarch.delivery.core.application.commands.CreateOrderCommand;
import microarch.delivery.core.application.commands.CreateOrderCommandHandler;
import microarch.delivery.core.domain.model.kernel.Volume;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import queues.basket.events.BasketEventsProto;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BasketEventsConsumerTest {

    private CreateOrderCommandHandler createOrderCommandHandler;
    private BasketEventsConsumer consumer;

    @BeforeEach
    void setUp() {
        createOrderCommandHandler = mock(CreateOrderCommandHandler.class);
        consumer = new BasketEventsConsumer(createOrderCommandHandler);
    }

    @Test
    void listen_ShouldCreateOrder_WhenBasketConfirmed() {
        // Arrange
        var basketId = UUID.randomUUID();
        var address = BasketEventsProto.Address.newBuilder().setCountry("Россия").setCity("Москва")
                .setStreet("Айтишная").setHouse("1").setApartment("2").build();
        var event = BasketEventsProto.BasketConfirmedIntegrationEvent.newBuilder().setBasketId(basketId.toString())
                .setAddress(address).setVolume(5).build();
        when(createOrderCommandHandler.handle(any(CreateOrderCommand.class))).thenReturn(UnitResult.success());

        // Act
        consumer.listen(event.toByteArray());

        // Assert
        var commandCaptor = ArgumentCaptor.forClass(CreateOrderCommand.class);
        verify(createOrderCommandHandler).handle(commandCaptor.capture());
        var command = commandCaptor.getValue();
        assertThat(command.getOrderId()).isEqualTo(basketId);
        assertThat(command.getAddress().getStreet()).isEqualTo("Айтишная");
        assertThat(command.getVolume()).isEqualTo(Volume.create(5).getValue());
    }
}

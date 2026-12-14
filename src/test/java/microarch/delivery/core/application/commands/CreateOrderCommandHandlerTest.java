package microarch.delivery.core.application.commands;

import microarch.delivery.core.domain.model.kernel.Location;
import microarch.delivery.core.domain.model.order.Order;
import microarch.delivery.core.ports.GeoClient;
import microarch.delivery.core.ports.OrderRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CreateOrderCommandHandlerTest {

    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final GeoClient geoClient = mock(GeoClient.class);

    @Test
    void CreateOrderCommandHandler_ShouldCreateOrderWithLocationFromGeo() {
        // Arrange
        var command = CreateOrderCommand.create(UUID.randomUUID(), "Россия", "Москва", "Айтишная", "1", "2", 5)
                .getValue();
        var location = Location.create(2, 2).getValue();
        when(geoClient.getLocation(command.getAddress())).thenReturn(location);
        var handler = new CreateOrderCommandHandlerImpl(orderRepository, geoClient);

        // Act
        var result = handler.handle(command);

        // Assert
        assertThat(result.isSuccess()).isTrue();
        var savedOrder = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).add(savedOrder.capture());
        assertThat(savedOrder.getValue().getId()).isEqualTo(command.getOrderId());
        assertThat(savedOrder.getValue().getLocation()).isEqualTo(location);
    }
}

package microarch.delivery.adapters.in.http;

import libs.errs.Error;
import libs.errs.UnitResult;
import microarch.delivery.adapters.in.http.model.Address;
import microarch.delivery.adapters.in.http.model.NewOrder;
import microarch.delivery.core.application.commands.CreateOrderCommand;
import microarch.delivery.core.application.commands.CreateOrderCommandHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class CreateOrderControllerTest {

    private CreateOrderCommandHandler createOrderCommandHandler;
    private CreateOrderController controller;

    @BeforeEach
    void setUp() {
        createOrderCommandHandler = mock(CreateOrderCommandHandler.class);
        controller = new CreateOrderController(createOrderCommandHandler);
    }

    @Test
    void createOrder_ShouldReturnCreated_WhenHandlerSuccess() {
        // Arrange
        var orderId = UUID.randomUUID();
        var address = new Address().country("Россия").city("Москва").street("Тверская").house("1").apartment("2");
        var newOrder = new NewOrder().id(orderId).address(address).volume(5);
        when(createOrderCommandHandler.handle(any(CreateOrderCommand.class))).thenReturn(UnitResult.success());

        // Act
        var response = controller.createOrder(newOrder);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getOrderId()).isEqualTo(orderId);
        verify(createOrderCommandHandler, times(1)).handle(any(CreateOrderCommand.class));
    }

    @Test
    void createOrder_ShouldReturnBadRequest_WhenCommandCreationFails() {
        // Arrange
        var address = new Address().country("Россия").city("Москва").street("Тверская").house("1").apartment("2");
        var newOrder = new NewOrder().id(UUID.randomUUID()).address(address).volume(0);

        // Act
        var response = controller.createOrder(newOrder);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        verifyNoInteractions(createOrderCommandHandler);
    }

    @Test
    void createOrder_ShouldReturnConflict_WhenHandlerFails() {
        // Arrange
        var address = new Address().country("Россия").city("Москва").street("Тверская").house("1").apartment("2");
        var newOrder = new NewOrder().id(UUID.randomUUID()).address(address).volume(5);
        when(createOrderCommandHandler.handle(any(CreateOrderCommand.class)))
                .thenReturn(UnitResult.failure(Error.of("fake-error", "fail")));

        // Act
        var response = controller.createOrder(newOrder);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
    }
}

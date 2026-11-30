package microarch.delivery.adapters.in.http;

import libs.errs.GeneralErrors;
import libs.errs.UnitResult;
import microarch.delivery.adapters.in.http.model.Location;
import microarch.delivery.core.application.commands.MoveCourierCommand;
import microarch.delivery.core.application.commands.MoveCourierCommandHandler;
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

class MoveCourierControllerTest {

    private MoveCourierCommandHandler moveCourierCommandHandler;
    private MoveCourierController controller;

    @BeforeEach
    void setUp() {
        moveCourierCommandHandler = mock(MoveCourierCommandHandler.class);
        controller = new MoveCourierController(moveCourierCommandHandler);
    }

    @Test
    void moveCourier_ShouldReturnOk_WhenHandlerSuccess() {
        // Arrange
        when(moveCourierCommandHandler.handle(any(MoveCourierCommand.class))).thenReturn(UnitResult.success());

        // Act
        var response = controller.moveCourier(UUID.randomUUID(), new Location(5, 6));

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(moveCourierCommandHandler, times(1)).handle(any(MoveCourierCommand.class));
    }

    @Test
    void moveCourier_ShouldReturnBadRequest_WhenLocationIsOutOfBoard() {
        // Act
        var response = controller.moveCourier(UUID.randomUUID(), new Location(0, 11));

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        verifyNoInteractions(moveCourierCommandHandler);
    }

    @Test
    void moveCourier_ShouldReturnConflict_WhenHandlerFails() {
        // Arrange
        var courierId = UUID.randomUUID();
        when(moveCourierCommandHandler.handle(any(MoveCourierCommand.class)))
                .thenReturn(UnitResult.failure(GeneralErrors.notFound("courier", courierId)));

        // Act
        var response = controller.moveCourier(courierId, new Location(5, 6));

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
    }
}

package microarch.delivery.adapters.in.jobs;

import libs.errs.UnitResult;
import microarch.delivery.core.application.commands.AssignOrdersCommand;
import microarch.delivery.core.application.commands.AssignOrdersCommandHandler;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AssignOrdersJobTest {

    private final AssignOrdersCommandHandler assignOrdersCommandHandler = mock(AssignOrdersCommandHandler.class);

    @Test
    void execute_ShouldCallAssignOrdersUseCase() {
        // Arrange
        when(assignOrdersCommandHandler.handle(any(AssignOrdersCommand.class))).thenReturn(UnitResult.success());
        var job = new AssignOrdersJob(assignOrdersCommandHandler);

        // Act
        job.execute(null);

        // Assert
        verify(assignOrdersCommandHandler, times(1)).handle(any(AssignOrdersCommand.class));
    }
}

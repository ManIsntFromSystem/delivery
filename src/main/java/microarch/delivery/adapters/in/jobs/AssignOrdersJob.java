package microarch.delivery.adapters.in.jobs;

import microarch.delivery.core.application.commands.AssignOrdersCommand;
import microarch.delivery.core.application.commands.AssignOrdersCommandHandler;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

@DisallowConcurrentExecution
@Component
public class AssignOrdersJob implements Job {
    private final AssignOrdersCommandHandler assignOrdersCommandHandler;

    public AssignOrdersJob(AssignOrdersCommandHandler assignOrdersCommandHandler) {
        this.assignOrdersCommandHandler = assignOrdersCommandHandler;
    }

    @Override
    public void execute(JobExecutionContext context) {
        assignOrdersCommandHandler.handle(new AssignOrdersCommand());
    }
}

package service.factory;
import exception.InvalidTaskException;
import model.HiringTask;
import model.stage.*;
import model.task.*;
import model.JobLevel;
import java.util.ArrayList;
import java.util.List;


public class TaskFactory {

    public static List<HiringTask> getAvailableTasksForStage(Enum<?> stage, JobLevel level) {
        List<HiringTask> tasks = new ArrayList<>();

        switch(level) {
            case JUNIOR:
                // solo task di tipo Interview (o semplici)
                if (stage instanceof SimpleStage) {
                    tasks.add(new InterviewTest()); // esempio, crea task di colloquio
                }
                break;

            case MID:
                if (stage instanceof TechnicalStage) {
                    tasks.add(new TechnicalTest());
                    tasks.add(new InterviewTest());
                }
                break;

            case SENIOR:
                if (stage instanceof ComplexStage) {
                    tasks.add(new InterviewTest());
                    tasks.add(new TechnicalTest());
                    tasks.add(new LogicTest());
                }
                break;
            default:
                throw new InvalidTaskException("Invalid Task value");
        }

        return tasks;
    }
}

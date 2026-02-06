package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CandidateTest {

    private Candidate candidate;

    @BeforeEach
    void setup() {
        candidate = new Candidate();
        candidate.setId();
        candidate.setName("Mario");
        candidate.setSurname("Rossi");
        candidate.setEmail("mario.rossi@email.com");
        candidate.setJobLevel(JobLevel.JUNIOR);
        candidate.setPosition(JobPosition.DEVELOPER);
        candidate.setProcess(new DummyProcess());
    }

    @Test
    void testFullName() {
        assertEquals("Mario Rossi", candidate.getFullName());
    }

    @Test
    void testAddTaskSetsInProcessStatus() {
        HiringTask task = new DummyTask();
        candidate.addTask(task);
        assertEquals(ApplicationStatus.IN_PROCESS, candidate.getStatus());
    }

    @Test
    void testAdvanceStageSucceedsWhenTasksCompleted() {
        HiringTask task = new DummyTask();
        task.complete();
        candidate.addTask(task);

        assertDoesNotThrow(() -> candidate.advanceStage());
    }

    @Test
    void dummyTest() {
        assertEquals(2, 1 + 1);
    }
}

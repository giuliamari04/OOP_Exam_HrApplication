package exception;

public class StageNotCompletedException extends RuntimeException {
    public StageNotCompletedException(String msg) {
        super(msg);
    }
}


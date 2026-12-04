package course.model;

public class Result<T> {
    private final T value;
    private final String message;

    public Result(T value, String message) {
        this.value = value;
        this.message = message;
    }

    public static <T> Result<T> ok(T value) {
        return new Result<>(value, "OK");
    }

    public T getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "Result{value=" + value + ", message='" + message + "'}";
    }
}

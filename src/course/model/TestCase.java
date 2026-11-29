package course.model;

public class TestCase {
    private String name;
    private TestStatus status;

    public TestCase(String name, TestStatus status) {
        this.name = name;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public TestStatus getStatus() {
        return status;
    }

    public void setStatus(TestStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return name + " [" + status + "]";
    }
}


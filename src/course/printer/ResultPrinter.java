package course.printer;

import course.model.TestCase;

public class ResultPrinter {
    public String format(TestCase tc) {
        return tc.getName() + ": " + tc.getStatus();
    }
}

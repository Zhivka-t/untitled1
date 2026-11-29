package course.printer;

import course.model.TestCase;

public class DetailedPrinter extends ResultPrinter {
    @Override
    public String format(TestCase tc) {
        return "Test Case: '" + tc.getName() + "' | Execution Status: " + tc.getStatus();
    }
}

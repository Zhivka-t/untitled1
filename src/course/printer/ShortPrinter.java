package course.printer;

import course.model.TestCase;

public class ShortPrinter extends ResultPrinter {
    @Override
    public String format(TestCase tc) {
        return "[" + tc.getStatus() + "] " + tc.getName();
    }
}

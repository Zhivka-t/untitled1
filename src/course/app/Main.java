package course.app;

import course.model.TestCase;
import course.model.TestStatus;

public class Main {
    public static void main(String[] args) {
        TestCase[] testCases = {
                new TestCase("Login Test", TestStatus.PASSED),
                new TestCase("Search Test", TestStatus.PASSED),
                new TestCase("Payment Test", TestStatus.FAILED),
                new TestCase("Checkout Test", TestStatus.FAILED),
                new TestCase("Logout Test", TestStatus.SKIPPED)
        };

        int passed = 0;
        int failed = 0;
        int skipped = 0;
        int notRun = 0;

        for (TestCase tc : testCases) {
            switch (tc.getStatus()) {
                case PASSED -> passed++;
                case FAILED -> failed++;
                case SKIPPED -> skipped++;
                case NOT_RUN -> notRun++;
            }
        }

        System.out.println("Passed: " + passed + ", Failed: " + failed + ", Skipped: " + skipped + ", Not run: " + notRun);
    }
}

package course.app;

import course.model.TestCase;
import course.model.TestStatus;

public class Main {
    public static void main(String[] args) {
        TestCase tc1 = new TestCase("Login Test", TestStatus.PASSED);
        TestCase tc2 = new TestCase("Checkout Test", TestStatus.FAILED);
        TestCase tc3 = new TestCase("Profile Update", TestStatus.NOT_RUN);

        TestCase[] suite = { tc1, tc2, tc3 };

        for (TestCase tc : suite) {
            System.out.println(tc);
        }
    }
}


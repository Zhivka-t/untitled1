package course.app;

import course.model.TestCase;
import course.model.TestStatus;
import course.printer.DetailedPrinter;
import course.printer.ResultPrinter;
import course.printer.ShortPrinter;

public class Main {
    public static void main(String[] args) {
        TestCase[] testCases = {
                new TestCase("Login Test", TestStatus.PASSED),
                new TestCase("Payment Test", TestStatus.FAILED),
                new TestCase("Logout Test", TestStatus.SKIPPED)
        };

        ResultPrinter[] printers = {
                new DetailedPrinter(),
                new ShortPrinter()
        };

        for (ResultPrinter printer : printers) {
            System.out.println("--- " + printer.getClass().getSimpleName() + " ---");
            for (TestCase tc : testCases) {
                System.out.println(printer.format(tc));
            }
            System.out.println();
        }
    }
}

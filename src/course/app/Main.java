package course.app;

import course.model.Result;
import course.model.TestCase;
import course.model.TestStatus;

public class Main {
    public static void main(String[] args) {
        Result<String> textResult = Result.ok("Operation completed");
        Result<Integer> countResult = Result.ok(42);
        Result<TestCase> testResult = Result.ok(new TestCase("Login Test", TestStatus.PASSED));

        System.out.println(textResult);
        System.out.println(countResult);
        System.out.println(testResult);
    }
}

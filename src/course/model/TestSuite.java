package course.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class TestSuite {
    private List<TestCase> testCases = new ArrayList<>();

    public void add(TestCase testCase) {
        testCases.add(testCase);
    }

    public int size() {
        return testCases.size();
    }

    public TestCase findByTitle(String title) {
        for (TestCase tc : testCases) {
            if (tc.getName().equals(title)) {
                return tc;
            }
        }
        return null;
    }

    public Map<TestStatus, Integer> countByStatus() {
        Map<TestStatus, Integer> counts = new EnumMap<>(TestStatus.class);
        for (TestStatus status : TestStatus.values()) {
            counts.put(status, 0);
        }
        for (TestCase tc : testCases) {
            TestStatus status = tc.getStatus();
            counts.put(status, counts.get(status) + 1);
        }
        return counts;
    }

    public List<String> titlesOf(TestStatus status) {
        List<String> titles = new ArrayList<>();
        for (TestCase tc : testCases) {
            if (tc.getStatus() == status) {
                titles.add(tc.getName());
            }
        }
        Collections.sort(titles);
        return titles;
    }
}

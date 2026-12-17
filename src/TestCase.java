public class TestCase {
    private int testCaseId;
    private int problemId;
    private String input;
    private String expectedOutput;

    public TestCase(int testCaseId, int problemId,
                    String input, String expectedOutput) {
        this.testCaseId = testCaseId;
        this.problemId = problemId;
        this.input = input;
        this.expectedOutput = expectedOutput;
    }

    public int getTestCaseId() {
        return testCaseId;
    }

    public int getProblemId() {
        return problemId;
    }

    public String getInput() {
        return input;
    }

    public String getExpectedOutput() {
        return expectedOutput;
    }

    
}
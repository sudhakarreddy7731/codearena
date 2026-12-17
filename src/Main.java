import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Problem p1 = new Problem(1, "Two Sum",
                "Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.",
                "Easy");

        Problem p2 = new Problem(2, "Binary Search",
                "Find target in a sorted array", "Easy");

        Problem p3 = new Problem(3, "Merge Intervals",
                "Merge overlapping intervals", "Medium");

        ProblemService ps = new ProblemService();
        ps.addProblem(p1);
        ps.addProblem(p2);
        ps.addProblem(p3);

        SubmissionService ss = new SubmissionService();
        int sid = 1;

        TestCase t1 = new TestCase(1, 1,
                "[2,7,11,15], 9", "[0,1]");

        TestCase t2 = new TestCase(2, 1,
                "[3,2,4], 6", "[1,2]");

        TestCase t3 = new TestCase(3, 2,
                "[1,2,3,4,5], 3", "2");

        TestCase t4 = new TestCase(4, 3,
                "[[1,3],[2,6],[8,10],[15,18]]",
                "[[1,6],[8,10],[15,18]]");

        TestCaseService ts = new TestCaseService();
        ts.addTestCase(t1);
        ts.addTestCase(t2);
        ts.addTestCase(t3);
        ts.addTestCase(t4);

        JudgeService js = new JudgeService();

        while (true) {

            System.out.println("\n===== CodeArena =====");
            System.out.println("1. Search problem by ID");
            System.out.println("2. View all problems");
            System.out.println("3. Submit code");
            System.out.println("4. View all submissions");
            System.out.println("5. View test cases");
            System.out.println("6. Judge submission");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int id = sc.nextInt();

            switch (id) {

                case 1:
                    System.out.println("Enter problem ID:");
                    int pid = sc.nextInt();

                    Problem p = ps.getproblemid(pid);

                    if (p != null) {
                        System.out.println("Title: " + p.getTitle());
                        System.out.println("Description: " + p.getDescription());
                        System.out.println("Difficulty: " + p.getDifficulty());
                    } else {
                        System.out.println("Problem not found");
                    }
                    break;

                case 2:
                    System.out.println("\nAll Problems:");

                    for (Problem problem : ps.getallproblesm()) {
                        System.out.println(problem.getId() + ". "
                                + problem.getTitle() + " ["
                                + problem.getDifficulty() + "]");

                        System.out.println("   " + problem.getDescription());
                    }
                    break;

                case 3:
                    System.out.println("Enter problem ID:");
                    int pid1 = sc.nextInt();

                    if (ps.getproblemid(pid1) == null) {
                        System.out.println("Problem not found");
                        break;
                    }

                    System.out.println("Enter code:");
                    sc.nextLine();
                    String code = sc.nextLine();

                    System.out.println("Enter language:");
                    String language = sc.next();

                    Submission s = new Submission(
                            sid++, pid1, code, language);

                    ss.addSubmission(s);

                    System.out.println("Submission successful!");
                    System.out.println("Submission ID: " + s.getSubmissionid());
                    break;

                case 4:
                    System.out.println("\nAll Submissions:");

                    for (Submission submission : ss.getallsubmissions()) {
                        System.out.println("Submission ID: "
                                + submission.getSubmissionid());

                        System.out.println("Problem ID: "
                                + submission.getProblemid());

                        System.out.println("Code: " + submission.getCode());
                        System.out.println("Language: " + submission.getLanguage());
                        System.out.println("Status: " + submission.getStatus());
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Enter problem ID:");
                    int pid2 = sc.nextInt();

                    ArrayList<TestCase> testCases =
                            ts.gettestcasebyproblemid(pid2);

                    if (!testCases.isEmpty()) {

                        System.out.println("\nTest Cases for Problem ID " + pid2);

                        for (TestCase t : testCases) {
                            System.out.println("Test Case ID: " + t.getTestCaseId());
                            System.out.println("Input: " + t.getInput());
                            System.out.println("Expected Output: " + t.getExpectedOutput());
                            System.out.println();
                        }

                    } else {
                        System.out.println("No test cases found");
                    }
                    break;

                case 6:
                    System.out.println("Enter submission ID:");
                    int sid1 = sc.nextInt();

                    Submission submissionToJudge =
                            ss.getsubmissionid(sid1);

                    if (submissionToJudge == null) {
                        System.out.println("Submission not found");
                        break;
                    }

                    ArrayList<TestCase> testCasesToJudge =
                            ts.gettestcasebyproblemid(
                                    submissionToJudge.getProblemid());

                    if (testCasesToJudge.isEmpty()) {
                        System.out.println("No test cases found for this problem");
                        break;
                    }

                    ArrayList<String> actualOutputs = new ArrayList<>();

                    sc.nextLine();

                    for (TestCase t : testCasesToJudge) {
                        System.out.println("Test Case ID: " + t.getTestCaseId());
                        System.out.println("Input: " + t.getInput());
                        System.out.println("Enter actual output:");

                        actualOutputs.add(sc.nextLine());
                    }

                    String result = js.evalutesubmission(
                            actualOutputs, testCasesToJudge);

                    submissionToJudge.setStatus(result);

                    System.out.println("Submission judged. Status: " + result);
                    break;

                case 7:
                    System.out.println("Exiting CodeArena...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
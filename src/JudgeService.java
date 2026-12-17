import java.util.ArrayList;

public class JudgeService {
    public String compareOutput(String actualOutput, String expectedOutput)
    {
        actualOutput = actualOutput.trim();
        expectedOutput = expectedOutput.trim();
        if(actualOutput.equals(expectedOutput))
        {
            return "Accepted";
        }
        else
        {
            return "Wrong Answer";
        }
    }
    public String evalutesubmission(ArrayList<String> actualOutputs,ArrayList<TestCase> testCases)
    {
        if(actualOutputs.size() != testCases.size())
        {
            return "Runtime Error";
        }
        for(int i=0;i<actualOutputs.size();i++)
        {
            String result = compareOutput(actualOutputs.get(i),testCases.get(i).getExpectedOutput());
            if(result.equals("Wrong Answer"))
            {
                return "Wrong Answer";
            }
        }
        return "Accepted";
    }
}

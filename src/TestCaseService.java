import java.util.ArrayList;

public class TestCaseService {
    ArrayList<TestCase> testCases = new ArrayList<>();
    void addTestCase(TestCase t)
    {
        testCases.add(t);   
    }
    ArrayList<TestCase> getalltestcases()
    {
        return testCases;
    }
    ArrayList<TestCase> gettestcasebyproblemid(int n)
    {
        ArrayList<TestCase> result = new ArrayList<>();
        for(TestCase t:testCases)
        {
           if(t.getProblemId()==n){
              result.add(t);
           }
        }
        return result;
    } 
}

import java.util.ArrayList;

public class ProblemService {
    private ArrayList<Problem> problems = new ArrayList<>();
    void addProblem(Problem p)
    {
        problems.add(p);      
    }
    ArrayList<Problem> getallproblesm()
    {
        return problems;
    }
    Problem getproblemid(int n)
    {
        for(Problem p:problems)
        {
           if(p.getId()==n){
              
              return p;
           }
        }
        return null;
    }
    
     
    
}

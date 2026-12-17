import java.util.ArrayList;

public class SubmissionService {
    private ArrayList<Submission> submissions = new ArrayList<>();
    void addSubmission(Submission s)
    {
        submissions.add(s);      
    }
    ArrayList<Submission> getallsubmissions()
    {
        return submissions;
    }
    Submission getsubmissionid(int n)
    {
        for(Submission s:submissions)
        {
           if(s.getSubmissionid()==n){
              
              return s;
           }
        }
        return null;
    }
}

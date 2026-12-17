public class Submission {
    private int submissionId;
    private int problemId;
    private String code;
    private String language;
    private String status;
    Submission(int submissionId,int problemId,String code,String language)
    {
        this.submissionId=submissionId;
        this.problemId=problemId;
        this.code=code;
        this.language=language;
        this.status="Pending";
    }
     void setStatus(String status){
        this.status=status;
    }
    int getSubmissionid(){
        return submissionId;
    }
    int getProblemid(){
        return problemId;
    }
    String getCode(){
        return code;
    }
    String getLanguage(){
        return language;
    }
    String getStatus(){
        return status;
    }
}

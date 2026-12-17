import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Problem p1=new Problem(1,"Two Sum","Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.","Easy");
        Problem p2=new Problem(2,"Binary Search ","Find target in a sorted array","Easy");
        Problem p3=new Problem(3,"Merge Intervals","Merge overlapping intervals","Medium");
         Scanner sc=new Scanner(System.in);
                ArrayList<Problem> problems = new ArrayList<>();
        problems.add(p1);
        problems.add(p2);
        problems.add(p3);
    ProblemService ps=new ProblemService();
   /*  ps.addProblem(p1);
    ps.addProblem(p2);
    ps.addProblem(p3);
    Problem p=ps.getproblemid(sc.nextInt());
    if(p!=null)
    {
        System.out.println("Problem found: " + p.getTitle());
    }
    else
    {
        System.out.println("Problem not found");
    }

    System.out.println("\nAll Problems:");
    ps.getallproblesm().forEach(problem -> {
        System.out.println(problem.getId() + ". " + problem.getTitle() + " [" + problem.getDifficulty() + "]");
        System.out.println("   " + problem.getDescription());
    });*/
    while(true)
    {
        int id=sc.nextInt();
        switch(id)
        {
            case 1:
            System.out.println("Enter problem id to search:");
            int pid=sc.nextInt();
            Problem p=ps.getproblemid(pid);
            if(p!=null)
            {
                System.out.println("Problem found: " + p.getTitle());
            }
            else
            {
                System.out.println("Problem not found");
            }
            break;
            case 2:
            System.out.println("\nAll Problems:");
            ps.getallproblesm().forEach(problem -> {
                System.out.println(problem.getId() + ". " + problem.getTitle() + " [" + problem.getDifficulty() + "]");
                System.out.println("   " + problem.getDescription());
            });
            break;
            case 3:
            System.out.println("Exiting...");
            return;
            default:
            System.out.println("Invalid choice. Please try again.");
        }
        
    }
  }
}


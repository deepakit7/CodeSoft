import java.util.Scanner;

public class StudentsMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of Subjects: ");
        int n = sc.nextInt();
        int[] marks = new int[n];

        for(int i=0; i<n; i++){
            System.out.print("Enter marks of subject "+(i+1)+": ");
            marks[i] = sc.nextInt();
        }
        int totalMarks = 0;
        for(int i=0; i<n; i++){
            totalMarks += marks[i];
        }
        String grade;
        double average = totalMarks/n;
        if(average >= 75 && average <= 100){
            grade = "A Grade";
        }
        else if(average< 75 && average >= 55){
            grade = "B Grade";
        }
        else if(average<55 && average>=33){
            grade = "C Grade";
        }
        else{
            grade = "Fail";
        }
        System.out.println("Total marks obtained is "+totalMarks+" out of "+(n*100));
        System.out.println("Percentage Obtained is "+average+"%");
        System.out.println("Grade ->"+grade);
        
    }
}

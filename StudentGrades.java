import java.util.Locale;
import java.util.Scanner;
public class StudentGrades {
    
    static final int maxNumber = 1000;
    static String[] studentNames = new String[maxNumber];
    static double[] studentGrades = new double[maxNumber];
    static int studentCount = 0;
    
    public static void addStudent(String name, double grade){
        if(studentCount < maxNumber){
            studentNames[studentCount] = name;
            studentGrades[studentCount] = grade;
            studentCount++;
        }
        else{
            System.out.println("Maximum number of students reached");
        }
    }
    
    public static void displayStudents(){
        System.out.println("Student list: ");
        for(int i=0; i<studentCount; i++){
            System.out.println((i+1) + ". " + studentNames[i] +
                    " \"Grade: " + studentGrades[i] + "\"");
        }
    }
    
    public static double calculateAverage(){
        if(studentCount >= 1){
            try{
            double sum = 0;
            for(int i=0; i<studentCount; i++){
                sum += studentGrades[i];
                }
            double result = sum / studentCount;
            return Math.floor(result * 100) / 100;
            }catch(ArithmeticException error){
            System.out.println("Error!");
            return 0;
            }
        }
        else{
            System.out.println("There are No student to calculate the average");
            return 0;
        }
    }
    
    public static void main(String[] args){
        Scanner enter = new Scanner(System.in);
        enter.useLocale(Locale.US);
        int choice;
        do{
            System.out.print("\n--- Student Managment System ---\n" +
                    "1. Add a new student\n" +
                    "2. Display students\n" +
                    "3. calculate average\n" +
                    "4. Exit\n" +
                    "Enter your choice: ");
            choice = enter.nextInt();
            enter.nextLine();
            
            switch(choice){
                case 1:
                    System.out.print("Enter student name: ");
                    String name = enter.nextLine();
                    System.out.print("Enter student grade: ");
                    try{
                        double grade = enter.nextDouble();
                        addStudent(name, grade);
                        System.out.println("Added successfully");
                    }catch(java.util.InputMismatchException error){
                        System.out.println("Error! you must enter only a number");
                        enter.nextLine();
                    }
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    double avg = calculateAverage();
                    System.out.println("Average student grade: " + avg);
                    break;
                case 4:
                    System.out.println("Program terminated.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }while(choice != 4);
        
        enter.close();
    }
}
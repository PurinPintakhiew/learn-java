import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();

        String grade = calculateGrade(gpa);

        System.out.printf("name: %s \n",name);
        System.out.printf("GPA: %.2f \n", gpa);
        System.out.printf("Grade: %s \n", grade);

        scanner.close();
    }

    public static String calculateGrade(double gpa) {
        if (gpa == 4) {
            return  "A";
        } else if(gpa >= 3.7){
            return "A-";
        } else if(gpa >= 3.3){
            return "B+";
        } else if(gpa >= 3) {
            return "B";
        } else if(gpa >= 2.7) {
            return "B-";
        } else if(gpa >= 2.3) {
            return  "C+";
        } else if(gpa >= 2) {
            return "C";
        } else if(gpa >= 1.7) {
            return "C-";
        } else if(gpa >= 1.3) {
            return "D+";
        } else if(gpa >= 1) {
            return "D";
        } else {
            return "F";
        }
    }
}
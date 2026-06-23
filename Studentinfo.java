import java.util.Scanner;

public class Studentinfo {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);

        //===== Collecting Student Information====
        System.out.print("Enter full Name");
        String fullName = input.nextLine();

        System.out.print("Enter Index number");
        String Indexnumber = input.nextLine();

        System.out.print("Enter Age");
        int age= input.nextInt();

        System.out.print("Enter Gender(M/F)");
        char gender = input.next().charAt(0);

        input.nextLine();// consume leftover newline

        System.out.print("Enter Department:");
        String department= input.nextLine();

        System.out.print("Enter level:");
        int level= input.nextInt();

        System.out.print("Enter GPA:");
        double gpa = input.nextDouble();


        //====Processing Information====
        String adultstatus=(age >= 18)?"YES":"NO";

        String academicClass;
        if(gpa >=3.5 && gpa<=4.0){
            academicClass="First Class";


        } else if (gpa >=3.0 && gpa<3.5){
            academicClass="Second Class Upper";

        } else if (gpa >=2.5 && gpa <3.0) {
            academicClass="Second Class Lower";


        }academicClass="Pass";

        //====Display Student Profile====
        System.out.println("\n===Student Profile===");
        System.out.println("Name:"+ fullName);
        System.out.println("index: "+Indexnumber);
        System.out.println("Age:"+ age);
        System.out.println("Gender:"+ gender);
        System.out.println("Deparment:"+department);
        System.out.println("level:"+level);
        System.out.println("gpa:"+gpa);
        System.out.println("Adult Status:"+adultstatus);
        System.out.println("Academic Class"+academicClass);
        System.out.println("=======================");

        input.close();

    }

}

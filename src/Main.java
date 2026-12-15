import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Employee[] employees = new Employee[4];

        employees[0] = new Employee();
        employees[1] = new Employee("Daniel", "Brown",420000.0 );
        employees[2] = new Employee();

        //Third one to ensure git add . update
        employees[3] = new Employee("What Zitt", "Touya", 1000000.0);

        employees[0].setFirstName("Emma");
        employees[0].setLastName("Wilson");
        employees[0].setSalary(350000.0);

        employees[2].setFirstName("Olivia");
        employees[2].setLastName("Taylor");
        employees[2].setSalary(390000.0);

        for (int i = 0; i < employees.length; i++){
            System.out.println(employees[i]);
        }
    }
}
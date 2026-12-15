public class Employee {

    private int id;
    private String firstName;
    private String lastName;
    private double salary;

    private static int idGenerator = 1;

    public Employee(){
        id = idGenerator++;
    }

    //Allow other classes to read private variables
    public int getId(){
        return id;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public double getSalary(){
        return salary;
    }

    //Allow other classes to modify private variables

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString(){
        return id + " " + firstName + " "
                + lastName + " " + salary;
    }

    public Employee(String firstName, String lastName, double salary){
        id = idGenerator++;
        setFirstName(firstName);
        setLastName(lastName);
        setSalary(salary);
    }
}

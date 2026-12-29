package corejava.datatypes;

public class Employee{
    private int employeeId;
    protected String name;          
    double salary;                  
    public boolean isActive;
    char grade;
    byte yearsOfExperience;
    short departmentCode;
    long phoneNumber;
    float rating;
    public static final String COMPANY_NAME = "ISS";

    public Employee() {
        this.employeeId = 0;
        this.name = "Unassigned";
        this.isActive = false;
    }

    public Employee(int employeeId, String name, double salary, boolean isActive,
                    char grade, byte yearsOfExperience, short departmentCode,
                    long phoneNumber, float rating) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.isActive = isActive;
        this.grade = grade;
        this.yearsOfExperience = yearsOfExperience;
        this.departmentCode = departmentCode;
        this.phoneNumber = phoneNumber;
        this.rating = rating;
    }

    public final void displayDetails() {
        double annualBonus = salary * 0.10;

        System.out.println("Company: " + COMPANY_NAME);
        System.out.println("ID: " + employeeId + " | Name: " + name + " | Active: " + isActive);
        System.out.println("Salary: " + salary + " | Bonus: " + annualBonus);
        System.out.println("Grade: " + grade + " | Exp: " + yearsOfExperience + " yrs | Dept: " + departmentCode);
        System.out.println("Phone: " + phoneNumber + " | Rating: " + rating);
    }

    public int getEmployeeId() {
        return employeeId;
    }
}
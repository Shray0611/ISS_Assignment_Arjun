package corejava.oops;

public class FullTimeEmployee extends Person implements Payable{
    private double monthlySalary;

    public FullTimeEmployee(String name, int age, double monthlySalary) {
        super(name, age);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void displayRole() {
        System.out.println(getName() + " is a Full-Time Employee.");
    }
    
    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

}
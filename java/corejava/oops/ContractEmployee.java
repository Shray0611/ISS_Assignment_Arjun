package corejava.oops;
public class ContractEmployee extends Person implements Payable{
    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(String name, int age, double hourlyRate, int hoursWorked) {
        super(name, age);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void displayRole(){
        System.out.println(getName() + " is a Contract Employee.");
    }

    @Override
    public double calculateSalary(){
        return hourlyRate*hoursWorked;
    }
}
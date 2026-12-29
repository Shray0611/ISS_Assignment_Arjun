package corejava.datatypes;

public class Main{
    public static void main(String[] args) {
        Employee defaultEmployee = new Employee();
        defaultEmployee.displayDetails();

        System.out.println(" Giving line break for next eomployee ---------");

        Employee constructedEmployee=new Employee(101, "Arjun", 60000.00, true,
                'A', (byte) 2, (short) 12,
                9876543210L, 4.5f);
        constructedEmployee.displayDetails();
    }
}
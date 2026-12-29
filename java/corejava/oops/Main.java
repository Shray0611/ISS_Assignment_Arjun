package corejava.oops;

public class Main{
    public static void main(String [] args){
        Person[] team = {
            new FullTimeEmployee("Riya", 26, 60000),
            new ContractEmployee("Karan", 29, 500, 100)
        };

        for(Person member : team){
            member.displayRole();
            Payable payableMember = (Payable) member;
            System.out.println("Salary: " + payableMember.calculateSalary());
        }
    }
}
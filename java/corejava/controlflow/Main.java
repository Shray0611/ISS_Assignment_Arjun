package corejava.controlflow;
public class Main{
    public static void main( String [] args){
        ControlFlow cf= new ControlFlow();
        System.out.println("Grade for 90: " + cf.evaluateGrade(90));
        System.out.println("Day 3: " + cf.getDayName(3));
        cf.printOddNumbers(15);
        System.out.println("Sum of 1-10: " + cf.calculateSum(10));
    }
}
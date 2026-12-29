package corejava.basics;

public class Main{
    public static void main(String [] args){
        Student s1 = new Student();
        
        s1.name = "Rahul";
        s1.age = 21;
        s1.rollNo = 101;

        s1.displayDetails();
        s1.studentStudy();
    }
}
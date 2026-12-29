package corejava.controlflow;
public class ControlFlow{

    public String evaluateGrade(int marks){
        if(marks>=90){
            return "A";
        }else if (marks >= 75) {
            return "B";
        } else if (marks >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    public String getDayName(int dayNumber) {
        switch(dayNumber) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: return "Invalid day";
        }
    }

    public void printOddNumbers(int limit){
        for(int i=1; i<=limit ; i++){
            if(i%2==0){
                continue;
            }
            System.out.println("Number :" + i);

        }
    }

    public int calculateSum(int n) {
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum += i;
            i++;
        }
        return sum;
    }


    public static void main(String[] args) {
        
    }
}
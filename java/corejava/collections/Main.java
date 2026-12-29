package corejava.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main{
    public static void main(String [] args){
        List<Integer> numbers = new ArrayList<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(10); 
        Collections.sort(numbers);
        System.out.println("Sorted List<Integer>: " + numbers);

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println("Set<Integer>: " + uniqueNumbers);

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(103, "Zoya"));
        studentList.add(new Student(101, "Arjun"));
        studentList.add(new Student(102, "Meera"));

        Collections.sort(studentList);
        System.out.println("Sorted by ID (Comparable): " + studentList);

        studentList.sort(new NameComparator());
        System.out.println("Sorted by Name (Comparator): " + studentList);

        Map<Student, Student> mentorMap = new HashMap<>();
        Student s1 = new Student(101, "Arjun");
        Student s2 = new Student(102, "Meera");
        Student mentor = new Student(201, "Prof. Sharma");

        mentorMap.put(s1, mentor);
        mentorMap.put(s2, mentor);

        
    }
}
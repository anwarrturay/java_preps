package collections;
// import java.io.File;
// import java.io.FileReader;
// import java.io.IOException;
// import java.util.Comparator;
// import java.util.Iterator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        HashSet<Integer> rId = new HashSet<>();
        HashMap<Integer, Student> ss = new HashMap<>();
        ArrayList<Student> studentsByAge = new ArrayList<>();
        ArrayList<Student> studentsByGrade = new ArrayList<>();


        students.add(new Student("John", 25, 90.0, 8028));
        students.add(new Student("Mary", 21, 89.7, 8104));
        students.add(new Student("David", 23, 67.6, 8410));
        students.add(new Student("Joseph", 27, 78.5, 7815));
        students.add(new Student("Sarah", 19, 95.0, 7723));

        for (Student s : students) {
            rId.add(s.registrationNumber);
            ss.put(s.registrationNumber, s);
        }

        // Custom Sorting with Comparator by age.
        studentsByAge.sort((student1, student2) -> Integer.compare(student1.age, student2.age));
        // Sorting students by grade using a comparator.
        studentsByGrade.sort((s1, s2) -> Double.compare(s1.grade, s2.grade));

        System.out.println("Search a student using their registration Number: ");
        if(scanner.hasNextInt()){
            int input = scanner.nextInt();
            Student foundStudent = ss.get(input);
            if (foundStudent != null) {
                System.out.println("Found student with registration number " + input + ": {" + foundStudent.name + " - " +foundStudent.age + " - "+ foundStudent.registrationNumber + " - "+foundStudent.grade + " }");
            } else {
                System.out.println("No student found with registration number " + input);
            }
        }else{
            System.out.println("Kindly enter a valid number");
        }
        
        for(Student s: students){
            System.out.println(s.name + " - " +s.age + " - " +s.registrationNumber + " - " +s.grade);
        }

        scanner.close();

    }
}

// Storage<String> d = new Storage<>();
// d.setData("Sadat Turay");
// String dResult = d.getData();
// System.out.println(dResult);

// Storage<Integer> s = new Storage<>();
// s.setData(350);

// int sResult = s.getData();
// System.out.println(sResult);
// public static void readFile() throws IOException {

// // creating a new instance of a file
// File file = new File("students.txt");

// // creating a new instance of file reader.
// FileReader reader = new FileReader(file);

// // close the reader.
// reader.close();
// }
// try {
// readFile();

// } catch (IOException error) {
// System.out.println("Unable to read the file.");
// }

// Box<String> namebox = new Box<>();
// namebox.setValue("Anwar");

// Box<Integer> numBox = new Box<>();
// numBox.setValue(129);

// Box<Double> grade = new Box<>();
// grade.setValue(78.9);

// System.out.println("NAME BOX: "+namebox.getValue());
// System.out.println("Number BOX: "+numBox.getValue());
// System.out.println("DOUBLE BOX: "+grade.getValue());

// ArrayList<Student> students = new ArrayList<>();

// students.add(new Student("John", 25, 90.0));
// students.add(new Student("Mary", 21, 89.7));
// students.add(new Student("David", 23, 67.6));

// // Custom Sorting with Comparator by age.
// students.sort((student1, student2) -> Integer.compare(student1.age,
// student2.age));

// // normal lambda operations
// students.sort((student1, student2) ->
// student1.name.compareTo(student2.name));

// Sorting with comparator by name.
// students.sort(Comparator.comparing(student -> student.name));

// for(Student student : students){
// System.out.println(student.name + " - " +student.age);
// }

// Iterator<Student> iterator = students.iterator();

// while(iterator.hasNext()){
// Student nextStudent = iterator.next();
// // if(nextStudent.name.contains("a")){
// // iterator.remove();
// // }
// System.out.println(nextStudent.name + " - " +nextStudent.age);
// }
// import java.io.File;
// import java.io.FileReader;
// import java.io.IOException;
// import java.util.Comparator;
// import java.util.Iterator;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("John", 25, 90.0));
        students.add(new Student("Mary", 21, 89.7));
        students.add(new Student("David", 23, 67.6));
        students.add(new Student("Joseph", 27, 78.5));
        students.add(new Student("Sarah", 19, 95.0));

        // Custom Sorting with Comparator by age.
        students.sort((student1, student2) -> Integer.compare(student1.age, student2.age));
        for (Student s : students) {
            System.out.println(
                    s.name + " - " + s.age + " - " + s.grade);
        }
    }
};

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
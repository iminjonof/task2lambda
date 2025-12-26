import java.nio.file.*;
import java.util.*;

public class Main {

    static List<Student> loadStudents(String file) throws Exception {
        return Files.lines(Paths.get(file))
                .map(l -> l.split(" "))
                .map(p -> new Student(p[0], p[1], Integer.parseInt(p[2])))
                .toList();
    }

    public static void main(String[] args) throws Exception {

        List<Student> students = loadStudents("studentsEN.txt");

        // 1) find students with grade 5
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(System.out::println);

        // 2) average of all grades
        double avg = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);
        System.out.println("Average = " + avg);

        // 3) count students with grade 5
        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("Grade 5 count = " + count);
    }
}
package TASK2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

    class Student {
        private String name;
        private String surname;
        private double score;

        public Student(String name, String surname, double score) {
            this.name = name;
            this.surname = surname;
            this.score = score;
        }

        public double getScore() {
            return score;
        }

        @Override
        public String toString() {
            return name + " " + surname + " (Score: " + score + ")";
        }
    }

    public class Task2Solution {
        public static void main(String[] args) {
            List<Student> studentList = new ArrayList<>();

            studentList.add(new Student("Alice", "Smith", 5));
            studentList.add(new Student("Bob", "Brown", 3));
            studentList.add(new Student("Charlie", "Davis", 4));
            studentList.add(new Student("David", "Evans", 5));
            studentList.add(new Student("Eve", "Wilson", 2));
            // --------------------------------------------------------------------------

            System.out.println("--- Stream 1: Students with a grade of 5 ---");
            studentList.stream()
                    .filter(s -> s.getScore() == 5)
                    .forEach(System.out::println);

            System.out.println("\n--- Stream 2: Average of all grades ---");
            double average = studentList.stream()
                    .mapToDouble(Student::getScore)
                    .average()
                    .orElse(0.0); // Returns 0.0 if the list is empty
            System.out.println("Average Grade: " + average);

            System.out.println("\n--- Stream 3: Count of students with a grade of 5 ---");
            long count = studentList.stream()
                    .filter(s -> s.getScore() == 5)
                    .count();
            System.out.println("Number of students with grade 5: " + count);
        }
    }

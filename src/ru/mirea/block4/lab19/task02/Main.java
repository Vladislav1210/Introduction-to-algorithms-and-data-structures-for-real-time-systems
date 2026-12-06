package ru.mirea.block4.lab19.task02;
import java.util.*;
public class Main {
    interface StudentInfo { String name(); double gpa(); }
    record Student(String name, double gpa) implements StudentInfo {}
    static class StudentNotFoundException extends Exception {
        StudentNotFoundException(String name) { super("Студент не найден: " + name); }
    }
    static StudentInfo find(StudentInfo[] students, String name) throws StudentNotFoundException {
        for (StudentInfo s : students) if (s.name().equalsIgnoreCase(name)) return s;
        throw new StudentNotFoundException(name);
    }
    public static void main(String[] args) {
        StudentInfo[] students = {new Student("Иванов Иван Иванович", 4.2), new Student("Петров Петр Петрович", 4.8)};
        Arrays.sort(students, Comparator.comparingDouble(StudentInfo::gpa).reversed());
        for (StudentInfo s : students) System.out.println(s);
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите ФИО: ");
        if (sc.hasNextLine()) try { System.out.println(find(students, sc.nextLine())); }
        catch (StudentNotFoundException e) { System.out.println(e.getMessage()); }
    }
}

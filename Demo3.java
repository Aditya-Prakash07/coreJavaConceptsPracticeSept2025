import java.util.*;
class Student{
    int rollNo;
    String name;
    float marks;
}
public class Demo3 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollNo = 101;
        s1.name = "John Doe";
        s1.marks = 85.5f;

        Student s2 = new Student();
        s2.rollNo = 102;
        s2.name = "Jane Smith";
        s2.marks = 90.0f;

        Student s3 = new Student();
        s3.rollNo = 103;
        s3.name = "Alice Johnson";
        s3.marks = 95.0f;

        Student  students[] = new Student [3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        System.out.println("Student Details:");
        for(Student s : students) {
            System.out.println("Roll No: " + s.rollNo);
            System.out.println("Name: " + s.name);
            System.out.println("Marks: " + s.marks);
            System.out.println();
        }
    }
}

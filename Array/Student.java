package Array;

class Problem1 {
    public static void main(String[] args) {

        int[] array = new int[5];
        array[0] = 10;
        array[1] = 20;
        array[2] = 30;
        array[3] = 40;
        array[4] = 50;
        for (int number:array) {
            System.out.println(number);
        }

        Student[] student = new Student[4];
        student[0] = new Student("Alice", 20, "A");
        student[1] = new Student("Bob", 22, "B");
        student[2] = new Student("Charlie", 21, "C");
        student[3] = new Student("David", 23, "D");

        for (Student s : student) {
            System.out.println(s);

            System.out.println("-----");
        }
    }
}

public class Student {
    String name;
    int age;
    String grade;

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Grade: " + grade;
    }

}
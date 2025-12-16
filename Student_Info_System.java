class Student {
    String name;
    int age;
    int marks;

    // Constructor
    Student(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
}

public class Student_Info_System {

    // Method to calculate average marks
    static double calculateAverage(Student[] students) {
        int total = 0;
        for (int i = 0; i < students.length; i++) {
            total = total + students[i].marks;
        }
        return (double) total / students.length;
    }

    public static void main(String[] args) {

        // Storing 3 student records
        Student[] students = new Student[3];
        students[0] = new Student("Aarav", 20, 85);
        students[1] = new Student("Meera", 21, 90);
        students[2] = new Student("Rahul", 19, 78);

        // Printing formatted output
        System.out.println("---- Student Information ----");
        System.out.println("Name\tAge\tMarks");

        for (int i = 0; i < students.length; i++) {
            System.out.println(
                    students[i].name + "\t" +
                            students[i].age + "\t" +
                            students[i].marks
            );
        }

        double average = calculateAverage(students);
        System.out.println("\nAverage Marks: " + average);
    }
}

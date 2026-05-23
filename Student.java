class Student {

    int studentId;
    String studentName;

    // Constructor
    Student(int studentId, String studentName) {

        this.studentId = studentId;
        this.studentName = studentName;
    }

    // Display Student Details
    void displayStudent() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}
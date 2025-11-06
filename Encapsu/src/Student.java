public class Student {
    String studentName;
    String studentID;
    double studentNumber;

    public Student(String studentName, String studentID, double studentNumber) {
        this.studentName = studentName;
        this.studentID = studentID;
        this.studentNumber = studentNumber;
    }
    public void GetStudentInfo(){
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID is: " + studentID);
        System.out.println("student Number: " + studentNumber);
    }
}

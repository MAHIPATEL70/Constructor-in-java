public class Demo22 {
    public static void main(String[] args) {
    //    Student s1 = new Student();

    //     // default values 
    //    System.out.println(s1.name);
    //    System.out.println(s1.name);
    //    System.out.println(s1.name);
    //    System.out.println(s1.name);

    // int x = 4; // local variable --> No default values
    }
}

/* default value -->
    Integer = 0
    floating = 0.0
    Boolean = false 
    String = null(nothing)
*/
class Student {
    String name; // information/data/characteristics --> instance variables
    int age;
    int rollNumber;
    String college;

    void markAttendance() { // behaviours --> instance methods
        System.out.println("Attendance marked by " + name);
    }
}
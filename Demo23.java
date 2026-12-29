public class Demo23 {
    public static void main(String[] args) {
        Student s1 = new Student("mahi",20,101,"IIT");

         System.out.println(s1.name);
         System.out.println(s1.age);
         System.out.println(s1.rollNumber);
         System.out.println(s1.college);
    }
}
class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    // default constructer 
       Student() {
    //     // name = "Mahi";
    //     // age = 28;
    //     // rollNumber = 101;
    //     // college = "IIT";
     }

    // Perameterized contructer
    Student (String n, int a, int r, String c) {
        name = n;
        age = a;
        rollNumber = r;
        college = c;
    }


}
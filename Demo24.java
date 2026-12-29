public class Demo24 {
    public static void main(String[] args) {
         Student s1 = new Student();
        // Student s2 = new Student("mahi");
        // Student s3 = new Student("mahi",20);
        // Student s4 = new Student("mahi",20,101);
        // Student s5 = new Student("mahi",20,101,"IIT");
        System.out.println(s1.name);
    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    Student () {
        // this.name = "Unknown";
        // this.age = 0;
        // this.rollNumber = 0;
        // this.college = "Unknown";
        this("Unknown",0,0,"Unknown");
        System.out.println("In first");
    }

    Student (String name){
      //  this.name = name;
      this(name,0,0,"Unknown");
      System.out.println("In second");
    }

    Student (String name , int age){
        // this.name = name;
        // this.age = age;
        this(name,age,0,"Unknown");
        System.out.println("In third");
    }

    Student (String name , int age , int rollNumber){
        // this.name = name;
        // this.age = age;
        // this.rollNumber = rollNumber;
         this(name,age,rollNumber,"Unknown");
        System.out.println("In forth");
    }

    Student (String name , int age , int rollNumber, String college){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;
        System.out.println("In fifth");
    }
}
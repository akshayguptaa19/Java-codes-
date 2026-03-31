import java.util.*;
public class Demo {
    public static void main(String[] args){
        // EngineeringStudent Es = new EngineeringStudent(); //normal
        // Es.markAttendance();
        // Es.attendLab();

        // CseEngineeringStudent cse = new CseEngineeringStudent(); //multi
        // cse.markAttendance();
        // cse.attendLab();

        // MedicalStudent Ms = new MedicalStudent(); //Hierrarchy
        // Ms.markAttendance();
        // Ms.medicine();

        // EngineeringStudent Es1 = new EngineeringStudent();
        // Es1.name = "akshay";
        // Es1.age = 19;
        // Es1.rollNo = 8;
        // Es1.college = "LPU";
        // Es1.print();

        EngineeringStudent es2 = new EngineeringStudent("Akshay", 19, 8, "LPU");
        es2.print();

    }
}
// types 
//simple inheritance
//multi
//hierarchical 
//multiple inheritance (not supported in java) --> due to the diamond problem --: 
// -->Soluation -> interfaces


/*
Parent (Superclass)  --> child (Subclass)
*/
// // #1  Simple inheritance
// class Student {
//     String name;
//     int age;

//     void markAttendance(){
//         System.out.println("Attendance marked");
//     }
// }

// class EngineeringStudent extends Student{
//     void attendLab(){
//         System.out.println("Lab attended");
//     }
// }


// #2 Multi inheritance
// A --> B --> C

/*
    Student
       |
    EngineeringStudent
       |
    CseEngineeringStudent
*/

// class Student {
//     String name;
//     int age;

//     void markAttendance(){
//         System.out.println("Attendance marked");
//     }
// }

// class EngineeringStudent extends Student{
//     void attendLab(){
//         System.out.println("Lab attended");
//     }
// }

// class CseEngineeringStudent extends EngineeringStudent{
//     void coding(){
//         System.out.println("coding kar le");
//     }
// }


// #3 Hierrarchy
//     A
//   /   \
//  B     C 

// class Student { //A
//     String name;
//     int age;

//     void markAttendance(){
//         System.out.println("Attendance marked");
//     }
// }

// class EngineeringStudent extends Student{ //B
//     void attendLab(){
//         System.out.println("Lab attended I am Engineer");
//     }
// }

// class MedicalStudent extends Student{ //C
//     void medicine(){
//         System.out.println("Goli khaa le");
//     }
// }



// super -> Reference of Parent object
// this -> Reference of current object

class Student{
    String name;
    int age;
    int rollNo;


    Student(){ }

    Student(String name, int age, int rollNo){
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    void print(){
        System.out.println(name +  " , "+ age+ " , " + rollNo);
    }

}

class EngineeringStudent extends Student{
    String college;

    EngineeringStudent(String name, int age,int rollNo,String college){
        super(name,age,rollNo);
        this.college = college;
    }

    void print(){
        super.print();
        System.out.println(college);
    }
}


//Build a console-based application to manage student records with features like add, update, delete, and view. 
// Focuses on core Java, OOP, collections, and file handling.

package StudentManagementSystem;

import java.io.IOException;
import java.util.List;

//after adding throws , throw and try and catch in other files , here as we are declaring evrything here in single line, it will throw error
//so adding throws alone here will remove the error, but
//should add try and catch to the method class as it will hint Exception error during runtime.
public class Main {
    public static void main(String[] args) throws StudentException {
        // create new object
        Student s1 = new Student(101, "Bhargavi", 19, "CSE");
        s1.displayDetails();
        Student s11 = new Student(100, "BA", 19, "IT");

        StudentsCollection sc = new StudentsCollection();
        // create student collection
        //initially student record wont be present , after adding we can view student records
        sc.viewStudents();
        sc.addStudent(s1);
        sc.addStudent(s11);
        sc.updateStudent(101, "Park", 19, "CSE");
        sc.deleteStudent(100);
        

        // Student s2 = new Student(102, "William", 20, "EEE");
        // Student s3 = new Student(103, "David", 18, "IT");
        // Student s4 = new Student(104, "Ben", 21, "CIVIL");
        // Student s5 = new Student(104, "Ben", 21, "CIVIL");
        // Student s6 = new Student(103, "Deva", 18, "IT");

        //put it in a list
        //3.2) Array List - instead of giving seperately put all in one array- organized
        // List<Student> students = List.of(s1, s2, s3, s4, s5, s6);

        List<Student> students = List.of(
        new Student(102, "William", 20, "EEE"),
        new Student(103, "David", 18, "IT"),
        new Student(104, "Ben", 21, "CIVIL"),
        new Student(104, "Ben", 21, "CIVIL"),
        new Student(103, "Deva", 18, "IT"),
        new Student(105, "Jason", 20, "EEE")
        );

        //looping each and adding the student:
        //adding try and catch to every exception method called.
        for (Student s : students){
            try {sc.addStudent(s);}
            catch(StudentException e){System.out.println(e.getMessage());}
        }

        System.out.println("=============================");
        // view student details
        sc.viewStudents();
        // sc.searchStudent(103);
        try {
            sc.searchStudent(103);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
        // sc.searchStudent(1000);
        try {
            sc.searchStudent(1000);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }
        //get student name by method in student class
        System.out.println(s1.getName());

        //update
        // sc.updateStudent(103, "Sunny", 23, "civil");
        try {
            sc.updateStudent(103, "Sunny", 23, "civil");
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }

        //delete
        try {
            sc.deleteStudent(105);
        } catch (StudentException e) {
            System.out.println(e.getMessage());
        }

        //instead we can add all in a same try and catch block
        try{
             sc.searchStudent(102);
             sc.updateStudent(103, "Sunny", 19, "civil");
        }catch(StudentException e){System.out.println(e.getMessage());}
        
        // get runtime input from the user using scanner, switch
        StudentConsole m = new StudentConsole();
        m.selectOperation();
        System.out.println("Returned to main");

        
        // after method overriding
        Student s7 = new Student(106, "Duncan", 18, "IT"); 
        s7.displayDetails();

        //throws error as interface cannot be instantiated directly.
        // StudentOperations so = new StudentOperations();

        //interface reference point to an object of a class, when we did implments:
        //left side - interface reference
        //right side - object creation for class
        StudentOperations so = new StudentsCollection();
        try{
            so.addStudent(s1);
            so.addStudent(s7);
            so.searchStudent(101);
        }catch(StudentException e){System.out.println(e.getMessage());}
        so.viewStudents();

        // as the person became abstract now it cannot be instantiated
        // Person p1 = new Person("adam", 21);
        // p1.displayDetails();

        //8) Polymorphism
        //runtime polymorphism
        Person p2 = new Student(107, "Rick", 21, "ECE") ;
        // Although the reference type is Person, the actual object is Student
        p2.displayDetails();
        //person reference is helping to access Person class methods
        p2.displayBasicDetails();
        System.out.println("------after--- display basic detail");
        System.out.println(p2.getName());
        System.out.println(p2.getAge());
        System.out.println("---------after getName and getAge");

        //The method getCourse() is undefined for the type Person
        //eventhough student object , it is a parent reference, so object's methods ar enot accessible
        //p2.getCourse();

        //8.1)method overloading wich is compile time polymorphism
        try{
            sc.searchStudent(105);
            sc.searchStudent("David");

            //void searchStudent(String name); after adding this in 
            so.searchStudent("bhargavi");
        }catch (StudentException e){
            System.out.println(e.getMessage());
        }
        try{
            //void searchStudent(String name); after adding this in 
            so.searchStudent("bhargavi");
        }catch (StudentException e){
            System.out.println(e.getMessage());
        }
        try{
            //void searchStudent(String name); after adding this in 
            so.searchStudent("Park");
        }catch (StudentException e){
            System.out.println(e.getMessage());
        }

        StudentsCollection sc2 = new StudentsCollection();
        try{
            sc2.loadStudents();
            //we will load the file and insert records this time in runtime
            StudentConsole studconsole = new StudentConsole(sc2);
            studconsole.selectOperation();
            sc2.saveStudents();
            System.out.println("Succesfully added in file!");
        }catch(StudentException e){ System.out.println("Fiel error:" + e.getMessage());}
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
}

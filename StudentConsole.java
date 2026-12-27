package StudentManagementSystem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentConsole {
    //4) to read input frim keyboard - runtime
    private Scanner scanner = new Scanner(System.in);
    //from here we can access the crud methods we created.
    private StudentsCollection sc = new StudentsCollection();

    //if we did not create constructor only main have access to the records from file
    //if constructor added this class also will have access to load file records
    public StudentConsole(StudentsCollection sc){
        this.sc = sc;
    }
    public StudentConsole(){
    }

    private void displayStudentOperations(){
        System.out.println("===== STUDENT Operation=====");
        System.out.println("Add Student - 1");
        System.out.println("Search student Records - 2");
        System.out.println("Update student - 3");
        System.out.println("Delete Student - 4");
        System.out.println("View Students - 5");
        System.out.println("Exit - 6");
        System.out.println("Enter no:");
    }

    public void selectOperation(){
        int option = 0;
        
        // try{
            do {
            displayStudentOperations();
            try {
                if (!scanner.hasNext()) {
                    break;
                }

            option = scanner.nextInt();
            scanner.nextLine();

                switch (option) {

                    case 1:
                        System.out.println("Add Student");
                        doAddStudent();
                        break;
                    case 2:
                        System.out.println("Search student Records - 2");
                        doStudentSearch();
                        break;
                    case 3:
                        System.out.println("Update student - 3");
                        doUpdateStudent();
                        break;
                    case 4:
                        System.out.println("Delete Student - 4");
                        doDeleteStudent();
                        break;
                    case 5:
                        // since we are just viewing not altering
                        System.out.println("View Students - 5");
                        sc.viewStudents();
                        break;
                    case 6:
                        System.out.println("Exiting application...");
                        return;
                    default:
                        System.out.println("Invalid option");
                }

            } catch (StudentException e) {
            System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {
            System.out.println("Give a valid number");
            scanner.nextLine();
            }

            } while (option != 6);
        // }
        // finally{
        //     scanner.close();
        // }
        
    }


    private void doAddStudent() throws StudentException{
        
        try{
            //id:
            System.out.println("Give student id:");
            int id = scanner.nextInt();
            scanner.nextLine();

            //name:
            System.out.println("Give student name:");
            String name = scanner.nextLine().trim();
            if(!name.matches("[a-zA-Z ]+")){
                throw new IllegalArgumentException("Name must contains only alphabets");
            }

            //age:
            System.out.println("Give student age:");
            int age = scanner.nextInt();
            scanner.nextLine();

            //course:
            System.out.println("Give student course:");
            String course = scanner.nextLine().trim();
            if(!course.matches("[a-zA-Z ]+")){
                throw new IllegalArgumentException("Course must contains only alphabets");
            }

            Student student = new Student(id, name, age, course);
            sc.addStudent(student);

            }
        catch(InputMismatchException e){
            System.out.println("Invalid ID or Age! They must be numbers!");
            scanner.nextLine();
         }
        catch(IllegalArgumentException e){
            System.out.println("Invalid Input" + e.getLocalizedMessage());
        }
        catch(StudentException e){
            System.out.println("Could not add student: " + e.getMessage());
        }
        
    }

    private void doStudentSearch() throws StudentException{
        System.out.println("Give the student id to search:");
        int id = scanner.nextInt();
        scanner.nextLine();
        try {
            sc.searchStudent(id);
        } catch (StudentException e) {
            System.out.println("Could not search student: " + e.getMessage());
        }
    }

    private void doUpdateStudent() throws StudentException{
        System.out.println("Give student id:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Give student name:");
        String name = scanner.nextLine();
        System.out.println("Give student age:");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Give student course:");
        String course = scanner.nextLine();

        try {
            sc.updateStudent(id, name, age, course);
        } catch (StudentException e) {
            System.out.println("Could not update student: " + e.getMessage());
        }
    }

    private void doDeleteStudent() throws StudentException{
         System.out.println("Give the student id to delete:");
        int id = scanner.nextInt();
        scanner.nextLine();
        try {
            sc.deleteStudent(id);
        } catch (StudentException e) {
            System.out.println("Could not delete student: " + e.getMessage());
        }
    }
}

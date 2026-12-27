package StudentManagementSystem;

//7) interface 
//we cannot create a instance / object for this 
public interface StudentOperations{

    //public abstract methods
    //by default it is public abstract void deleteStudent(int id);
   
    void addStudent(Student student) throws StudentException;
    void viewStudents();
    void searchStudent(int id) throws StudentException;
    void searchStudent(String name) throws StudentException;
    void updateStudent( int id, String name, int age, String course) throws StudentException;
    void deleteStudent(int id) throws StudentException;
}

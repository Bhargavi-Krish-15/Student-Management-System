package StudentManagementSystem;

//9)Exception
//my custom exception which we inheritted from java exception class
public class StudentException extends Exception {
    public StudentException(String message){
        super(message);
    }
}

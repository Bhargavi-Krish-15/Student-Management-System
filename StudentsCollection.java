package StudentManagementSystem;
import java.io.IOException;
// 3.1) Collection HashMap
import java.util.HashMap;

public class StudentsCollection implements StudentOperations{
    // the student prototype is used instead of importing the whole class because we are already in the same package and we can access the class directly and the methods in the class are public so we can access them directly.
    
    //this map stores Student objects as its values.
    private HashMap<Integer, Student> students = new HashMap<>();

    //student file storage
    private StudentFileStorage fs = new StudentFileStorage();


    //validate the student attributes before we add or update
    //9)Operators:
    private void validateStudent(int id, String name, int age, String course) throws StudentException{
        if(id<= 0){throw new StudentException("Id must be positive");}
        if(name == null | name.trim().isEmpty()){throw new StudentException("Name must not be Empty");}
        if(age<= 0){throw new StudentException("Age must be positive");}
        if(course == null | name.trim().isEmpty()){throw new StudentException("Course must not be Empty");}
    }
    
    //Add student:
    //after interface - adding override
    @Override
    public void addStudent(Student student) throws StudentException{
        int id = student.getId();
        // if already present we can give false, else add it 
        if(students.containsKey(id)){
            //System.out.println("ID already present");
            throw new StudentException("Student ID already exists!");
            //return;
        }
        validateStudent(id, student.getName(), student.getAge(), student.getCourse());
        students.put(id, student);
        System.out.println("Successfully added student - "+ student.getId() + " " + student.getName() + " " + student.getAge() + " " + student.getCourse());
    }

    //View all students:
    @Override
    public void viewStudents(){
        System.out.println("Students Record: ");

        if(students.isEmpty()){
            System.out.println("No Student Records present!");
            return ;
        }
        //since hashmap, we use .values
        // for(Student s: students.values()){s.displayDetails();}
        //as students extends person
        //upcasting
            for(Person p: students.values()){
            p.displayDetails();
        }
    }

    //get the student by id:
    @Override
    public void searchStudent(int id) throws StudentException{
        Student s = students.get(id);
        System.out.println("Student searched by id: " +id);
        if(s == null){
            // System.out.println("Student cannot be retrieved by id");
            // return ;
            throw new StudentException("Student not found! Student cannot be retrieved by this id: " +id);
        }
        s.displayDetails();
    }

    //get the student by name:
    public void searchStudent(String name){
        System.out.println("Student searched by name:" + name);
        for(Student s : students.values()){
            if(s.getName().equalsIgnoreCase(name)){
                s.displayDetails();
                return;
            }
        }
        System.out.println("Student cannot be retrieved by the name " + name);
    }

    //Update student:
    @Override
    public void updateStudent(int id, String name, int age, String course) throws StudentException{
        Student s = students.get(id);
        if(s == null){
            // System.out.println("No Record Found");
            throw new StudentException("Student not found");
            // return ;
        }

        validateStudent(id, name, age, course);
        s.setAge(age);
        s.setCourse(course);
        s.setName(name);

        System.out.println("Student Record "+ id + " update successfully");
        s.displayDetails();
    }

    @Override
    public void deleteStudent(int id) throws StudentException{
        if(!students.containsKey(id)){
            // System.out.println("Student id not found");
            throw new StudentException("Student is not found");
            // return ;
        }
        students.remove(id);
        System.out.println("Student record " + id + " deleted successfully");
    }


    public void loadStudents() throws IOException, StudentException{
        //the file that we stored is arraylist here we converto hash map
        for (Student student : fs.loadStudents()){
            int id = student.getId();
            validateStudent(id, student.getName(), student.getAge(), student.getCourse());

            if (students.containsKey(id)){
                throw new StudentException("Duplicate id");
            }
            students.put(id, student);
        }
    }

    public void saveStudents() throws IOException{
        //we will pass all the Student objects currently stored in the HashMap to our file storage class.
        fs.save(students.values());
    }
}

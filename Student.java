package StudentManagementSystem;

// 5) Inheritance - created a new person class , so commenting all the person's attributes here
//concrete class
public class Student extends Person{
    // 1) Encapsulation - Access Modifier - control where classes, methods, fields, and other members can be read or modified
    private int id;
    // private String name;
    // private int age;
    private String course;


    // 2)constructor - for new object creation
    public Student(int id, String name, int age, String course){
        this.id = id;
        super(name, age);
        this.course = course;
    }

    //1.2) Encapsulation - to read and update an object's internal (often private) data.
    // Controlling the data 
    public void setId(int id) {
        this.id = id;
    }

    // public void setName(String name) {
    //     this.name = name;
    // }

    // public void setAge(int age) {
    //     this.age = age;
    // }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getId() {
        return id;
    }

    // public String getName() {
    //     return name;
    // }

    // public int getAge() {
    //     return age;
    // }

    public String getCourse() {
        return course;
    }

    // 6) Method overriding
    // calling person's - parent abstract methood ovveride
    @Override
    public void displayDetails(){
        System.out.println("=======Student Details=======");
        System.out.println("Id: "+ id);
        
        super.displayBasicDetails();
        // System.out.println("Name: "+ name);
        // System.out.println("Age: "+ age);
        //since the name, age attribute is from another class
        System.out.println("Name: "+ getName());
        System.out.println("Age: "+ getAge());
        System.out.println("Course: "+ course);
        System.out.println("=============================");
    }
    //if we comment this method it threw error , as it requires absract methods to be implemented mandatorily
    
    
}



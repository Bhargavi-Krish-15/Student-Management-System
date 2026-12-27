package StudentManagementSystem;
//7)abstract class - declares what a child class must implement without providing the actual implementation.
public abstract class Person {
    private String name;
    private int age;

    public Person(String name,int age){
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayBasicDetails(){
        System.out.println("Name: "+ name);
        System.out.println("Age: " + age);
    }

    public abstract void displayDetails();
    
}

package StudentManagementSystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
//10)file management
public class StudentFileStorage {
    //file path
    private File f = new File("students.txt");
    //10.1)Write
    //collections is sent here - as we are sending group of students to be saved in the document
    public void save(Collection<Student> students) throws IOException {
        //as we are writin strings we can use buffered writer
        //this line asks for throws IOException
        BufferedWriter writer = new BufferedWriter(new FileWriter(f));
        try{
            for(Student student: students){
                String line = student.getId() + "|" + student.getName() + "|" + 
                              student.getAge() + "|" + student.getCourse();
                writer.write(line);
                writer.newLine();
            }
        }catch(IOException e){
            throw new IOException("invalid content!",e);
        }finally{
            writer.close();
        }
    }

    //10.2) Read
    public ArrayList<Student> loadStudents() throws IOException{
        //read file: add student contents and read that
        ArrayList<Student> contents = new ArrayList<>();
        if(!f.exists()){
            return contents;
        }
        BufferedReader reader = new BufferedReader(new FileReader(f));
        try{
            String line;
            while ((line = reader.readLine()) != null){
                String[] data = line.split("\\|");
                // we stored our records with "|" sepertaed , so we can split using that
                //as this is array, we can use index to read
                //aa they are in strings we need to parse int from string
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];

                Student student = new Student(id, name, age, course);
                contents.add(student);

            }
        }catch(IOException e){
            throw new IOException("invalid content!",e);
        }finally{
            reader.close();
        }
        return contents;
    }
}



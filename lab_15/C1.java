
import java.util.ArrayList;
import java.util.List;
public class C1 {
    public static void main(String[] args) {
        List<Student> stuData = new ArrayList<Student>();

        Student s1 = new Student(101, "Jay");
        Student s2 = new Student(102, "Raj");
        stuData.add(s1);
        stuData.add(s2);

        for(int i=0;i<stuData.size();i++){
            System.out.println(stuData.get(i).id);
            System.out.println(stuData.get(i).name);

        }
    }
}

class Student{
    int id;
    String name;

    public Student(int id,String name) {
        this.id = id;
        this.name = name;
    }    
}

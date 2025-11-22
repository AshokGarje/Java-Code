class Student{
    int rollNo;
    String name;
    double marks;
}

public class arrayOfObject {
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.rollNo = 101;
        s1.name = "Suraj";
        s1.marks = 96;

        s2.rollNo = 102;
        s2.name = "Shriram";
        s2.marks = 90;

        s3.rollNo = 103;
        s3.name = "Bhagwan";
        s3.marks = 93;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        // for(int i =0;i<students.length;i++){
        //     System.out.println(students[i].name + " : " + students[i].marks);
        // }

        for(var s : students){
            System.out.println(s.name + " : " + s.marks);
        }

        
    }
}

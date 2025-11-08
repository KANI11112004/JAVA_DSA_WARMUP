package OOPS;

class Students{
    int rollNo;
    String name;
    double marks;

    //Default constructor
    Students(){
        rollNo = 0;
        name = "Unknown";
        marks = 0.0;
    }

    //Parameterized constructor
    Students(int r, String n, double m){
        rollNo = r;
        name = n;
        marks = m;
    }

    //Copy Constructor
    Students(Students s){
        this.rollNo = s.rollNo;
        this.name = s.name;
        this.marks = s.marks;
    }

    void display(){
        System.out.println("Roll no. : "+rollNo+", Name: "+name+", Marks: "+marks);
    }
}

public class Constructor {
    public static void main(String[] args) {

        //Using default constructor
        Students s1 = new Students();
        System.out.println("The default details of the student: ");
        s1.display();

        //Using parameterized constructor
        Students s2 = new Students(1,"Ram",98.0);
        System.out.println("The details of student s2: ");
        s2.display();

        //Using copy constructor to create s3 from s2
        Students s3 = new Students(s2);
        System.out.println("The details of student s3: ");
        s3.display();
    }   
}

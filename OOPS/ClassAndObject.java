package OOPS;

// Understanding Class and Object

//A simple class Student
class Student {
    // Attributes of the class (properties)
    int rollNo;
    String name;
    double marks;

    // Method to display the student's details
    void display() {
        System.out.println("Roll no. : " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class ClassAndObject{
    public static void main(String[] args) {

        //Creating object of student class
        Student s1 = new Student();
         
        //Assigning values using object s1
        s1.rollNo = 1;
        s1.name = "Kanishka";
        s1.marks = 96.4;

        //Displaying student s1's details
        System.out.println("The details of the student: ");
        s1.display();
    }
}

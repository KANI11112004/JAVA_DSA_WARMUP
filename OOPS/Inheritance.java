package OOPS;

class Person{
    String name;
    int age;

    void display(){
        System.out.println("Name: "+name+", Age: "+age);
    }
}

class SchoolStudent extends Person{
    int roll;
    double marks;

    void showStudent(){
        System.out.println("Roll: "+roll+", Marks: "+marks);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        SchoolStudent s = new SchoolStudent();
        s.name = "Ram";
        s.age = 15;
        s.roll = 10;
        s.marks = 80.6;
        s.display();
        s.showStudent();
    }
}

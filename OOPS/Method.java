package OOPS;

class StudentsDetails{
    int rollNo;
    String name;
    double marks;

    //Method to set details
    void setDetails(int rollNo, String name, double marks){
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    //Method to update marks
    void updateMarks(double marks){
        this.marks = marks;
    }

    //Method to display details
    void display(){
        System.out.println("Roll no. : "+rollNo+", Name: "+name+", Marks: "+marks);
    }
}

public class Method {
    public static void main(String[] args) {
        StudentsDetails s1 = new StudentsDetails();
        s1.setDetails(1,"Sita",99.3);

        s1.display();

        //Update marks using updateMarks method
        s1.updateMarks(99.4);
        System.out.println("The updated detials: ");
        s1.display();
    }
}

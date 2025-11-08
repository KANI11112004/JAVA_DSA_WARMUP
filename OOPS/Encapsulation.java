package OOPS;

class StudentsDetail{
    private int roll;
    private String name;
    private double marks;

    // Public setter to set roll
    public void setRoll(int roll){
        this.roll = roll;
    }

    //Public getter to get roll
    public int getRoll(){
        return roll;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setmarks(double marks){
        if(marks>=0 && marks<=100){
            this.marks = marks;
        }
        else{
            System.out.println("Invalid marks");
        }
        
    }

    public double getmarks(){
        return marks;
    }

    public void display(){
        System.out.println("Roll: "+roll+", Name: "+name+", Marks: "+marks);
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        StudentsDetail s1 = new StudentsDetail();
        s1.setRoll(5);
        System.out.println("Roll: "+s1.getRoll());

        s1.setmarks(85.5);
        s1.setName("Ram");

        s1.display();
    }
}
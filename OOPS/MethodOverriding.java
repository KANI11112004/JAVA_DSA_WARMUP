package OOPS;


class People{
    String name;
    void display(){
        System.out.println("Name: "+name);
    }
}

class Child extends People{
    int roll;
    @Override
    void display(){
        System.out.println("Roll: "+roll+", Name: "+name);
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
        People p = new People();
        p.name = "Raghav";
        p.display();


        Child c = new Child();
        c.name = "Sita";
        c.roll = 5;
        c.display();
    }
}
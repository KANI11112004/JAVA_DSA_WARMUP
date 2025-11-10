package OOPS;

abstract class Shape{
    abstract void draw();

    void showType(){
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape{
    void draw(){
        System.out.println("Drawing a circle.");
    }
}

interface Animals{
    void sound();
}

class Dogs implements Animals{
    public void sound(){
        System.out.println("Dog barks.");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.draw();
        s.showType();

        Animals a = new Dogs();
        a.sound();
    }
}
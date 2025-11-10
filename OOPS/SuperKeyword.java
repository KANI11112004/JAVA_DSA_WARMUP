package OOPS;

class Parent{
    int x;
    Parent(int x){
        this.x = x;
        System.out.println("Parent constructor, x = "+x);
    }
    void display(){
        System.out.println("Parent display.");
    }
}

class Children extends Parent{
    int y;
    Children(int x, int y){
        super(x);
        this.y = y;
        System.out.println("Child contructor,y = "+y);
    }
    void display(){
        System.out.println("Child display.");
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Children c = new Children(10, 20);
        c.display();
    }
}

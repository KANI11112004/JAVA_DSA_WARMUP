package OOPS;

interface Printable{
    void print();
}

interface Showable{
    void show();
}

class Demo implements Printable, Showable{
    public void print(){
        System.out.println("Printing something.");
    }

    public void show(){
        System.out.println("Showing something.");
    }
}

public class Interface {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.print();
        d.show();

        Printable p = new Demo();
        p.print();
       // p.show();  ---This is not allowed as Printable does not have a show method

    }
}

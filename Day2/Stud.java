package Day2;

public class Stud {
    String name;
    Stud(String name){this.name=name;}
    void display(){System.out.println("student name:"+this.name);}
    public  static void main(String[] args)
    {
        new Stud("hari").display();
    }
}

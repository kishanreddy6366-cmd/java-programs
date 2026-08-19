package Day2;

public class Animal {
    void eat()
    {
        System.out.println("dog eats");
    }
    static class dog extends Animal
    {
        void bark()
        {
            System.out.println("dog barks");
        }
    }
    public static void main(String[] args){
        dog d=new dog();
        d.bark();
    }
}

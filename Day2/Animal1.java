package Day2;

public class Animal1 {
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
    static class Cat extends dog
    {
        void meo() {
            System.out.println("Cat Meows");
        }
    }

    public static void main(String[] args) {

        Cat c = new Cat();

        c.eat();
        c.bark();
        c.meo();
    }

}


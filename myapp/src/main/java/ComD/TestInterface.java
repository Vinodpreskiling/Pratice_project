package ComD;
interface Animal {
    void sound();   // public abstract by default
}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog barks");
    }
}

public class TestInterface {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}

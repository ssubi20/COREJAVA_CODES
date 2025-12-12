package basic;

class Animal {
    void eat() {
        System.out.println("Animal is eating.....");
    }
}

class Cow extends Animal {
    void moo() {
        System.out.println("Moooooo...");
        System.out.println();
    }
}

public class Single_inheritance {

    public static void main(String[] args) {
        Cow obj = new Cow();
        obj.eat();
        obj.moo();
    }
}


package basic;
abstract class Animals{
	abstract void sound ();
void eat () {
	System.out.println("THIS ANIMAL EATS FOOD");
}
}
class Cat extends Animals {
	void sound () {
		System.out.println("MEOW MEOW");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		Animals a= new Cat();
		a.sound();
		a.eat();
	}

}

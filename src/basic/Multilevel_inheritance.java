package basic;
class Animal_a{
	void eat () {
		System.out.println("Goat is eating..");
	}
}
class Goat_a extends Animal_a{
	void sound() {
		System.out.println("meegghhhh...");
	}
}
class kid_a extends Goat_a{
	void weep() {
		System.out.println("weeping...");
	}
}
public class Multilevel_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		kid_a b =new kid_a();
		b.eat();
		b.sound();
		b.weep();

	}

}

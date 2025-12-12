package basic;
class Animal_b{
	void eat() {
		System.out.println("Animal is eating...");
	}
}
class lion extends Animal_b{
	void roar() {
		System.out.println("RRRrrrr....");
	}
}
class tiger extends Animal_b{
	void roarr() {
		System.out.println("WRRrrr...");
	}
}
public class Hiearchical_inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		lion a=new lion();
		a.eat();
		a.roar();
		tiger b=new tiger();
		b.eat();
		b.roarr();
		

	}

}

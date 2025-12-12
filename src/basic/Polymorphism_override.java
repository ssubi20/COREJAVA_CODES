package basic;
class mammal{
	String name ="mammal";
	public void sound() {
		System.out.println("mammal like sound");
	}
}
class dog_9 extends mammal{
	String name ="dog";
	public void sound() {
		super.sound();
		System.out.println("dog barks");
	}
	void PrintInfo() {
	System.out.println("parent name:" +super.name);
	super.sound();
	System.out.println("child name:"+name);
	sound();
}
}
public class Polymorphism_override {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		mammal a=new mammal();
		a.sound();
		dog_9 b=new dog_9();
		b.sound();
		b.PrintInfo();

	}

}

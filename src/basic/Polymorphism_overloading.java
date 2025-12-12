package basic;
class poly{
	void Display() {
		System.out.println("Simple function");
	}
	void Display(int a) {
		System.out.println(a);
	}
	void Display(int a,int b) {
		if(a>b) {
			System.out.println(a);
		}
		else {
			System.out.println(b);
		}
	}
}
public class Polymorphism_overloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Methodd overloading");
		poly obj=new poly();
		obj.Display();
		obj.Display(5);
		obj.Display(22,78);

	}

}

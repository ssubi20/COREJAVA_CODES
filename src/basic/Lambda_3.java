package basic;
interface Condition {
	void ifElse (int a,int b);
	public static void add()
	{
		int a=10;
		int b=20;
		System.out.println("addition value is:" +(a+b));
	}
	public static void sub() {
		int a=10;
		int b=20;
		if(a>b) {
			System.out.println("a is big");
		}
		else {
			System.out.println("b is big");
		}
	}
}

public class Lambda_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Condition cos =(a,b) ->{
			if(a==b) {
				System.out.println("same number");
			} else {
				System.out.println("different number");
			}
		};
		
		cos.ifElse (10,10);
		Condition.add();
		Condition.sub();

	
		}
	}



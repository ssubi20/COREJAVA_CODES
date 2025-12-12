package basic;
class bike{
	static int wheels=4;
	
	String color;
	int wheels2=2;
}
class mathutil{
	static int Square (int x) {
		return x*x;
		
	}
}
public class Lambda_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result=mathutil.Square(5);
		System.out.println(result);
		System.out.println("main method for static block");
		System.out.println(bike.wheels);
		bike obj=new bike();
		System.out.println(obj.wheels2);

	}

}

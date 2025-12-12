package basic;
interface greeting{
	void sayhello();
	default void display() {
		System.out.println("hello");
	}
}
public class Lambda_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		greeting greet=()-> {
			System.out.println("hello this id lambda");
		};
		greet.sayhello();
		greet.sayhello();
		greet.sayhello();
	}
}
package basic;
interface contract1{void sim1(int a,int b);
public static void rule0() {
	System.out.println("rule 0");
}
public default void rule1() {
	System.out.println("rule 1");
	}
}
public class Lambda_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		contract1 cc1 =(a,b)-> {
			System.out.println("functional interface" +(a+b));
		};
		cc1.sim1(10,20);
		contract1.rule0();
		cc1.rule1();

	}

}

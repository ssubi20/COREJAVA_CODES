package basic;
import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner (System.in);
		System.out.println("Enter Your Surname:");
		char surname =sc.next().charAt(0);
		sc.nextLine();
		System.out.println("Enter your Name:");
		String name=sc.nextLine();
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		System.out.println("Enter a float value:");
		float f=sc.nextFloat();
		System.out.println("Enter a double value:");
		double d1=sc.nextDouble();                                   
		System.out.println("Enter a short value:");
		short s1=sc.nextShort();
		System.out.println("Enter a byte value:");
		byte b1=sc.nextByte();
		
		System.out.println("YOUR SURNAME:" +surname);
		System.out.println("YOUR NAME:" +name);
		System.out.println("AGE:" +age);
		System.out.println("FLOAT :" +f);
		System.out.println("DOUBLE:" +d1);
		System.out.println("SHORT:" +s1);
		System.out.println("BYTE:" +b1);
		
		sc.close();

	}

}
   
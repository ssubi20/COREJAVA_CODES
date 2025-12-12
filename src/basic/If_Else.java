package basic;
import java.util.Scanner;

public class If_Else {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj = new Scanner (System.in);
		System.out.println("Enter the number:");
		int number=obj.nextInt();
		if(number==10)
		{
			System.out.println(number +"can proceed");
		}
		else
		{
			System.out.println(number+ "cant proceed sorry");
		}
			

	}

}


package basic;

public class Nested_if_ex1 { 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		int n=4;
		if (n >=0)
		{ if(n <5) 
		{ 
			System.out.println("average");
			} 
		else if(n >=5&& n <=9)
		{ 
			System.out.println("good");
			} 
		else if(n==10)
		{ 
			System.out.println("excellent");
			} else//inner else 
				{
				System.out.println("enter invalid number"); 
				}
		} else//outer else {
	System.out.println("number should not be zero"); } }


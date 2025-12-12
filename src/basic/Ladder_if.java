package basic;

public class Ladder_if {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=2022;
		if(a>=2000&&a<=2010)
		{
			System.out.println("first decade");
		}
		else if(a>=2011&&a<2020)
		{
			System.out.println("second decade");
		}
		else if(a>=2021&&a<=2030)
		{
			System.out.println("third decade");
		}
		else
		{
			System.out.println("invalid decade");
		}

	}

}

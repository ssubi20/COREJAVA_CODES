package basic;


public class Operator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10 ,b=15;
		System.out.println("Airthmetic operator");
		System.out.println("a+b:" + (a+b));
		System.out.println("a-b:" + (a-b));
		System.out.println("a*b:" + (a*b));
		System.out.println("a/b:" + (a/b));
		System.out.println("a%b:" +(a%b));
		
		System.out.println("\n Relational operator");
		System.out.println("a==b:" + (a==b)) ;
    	System.out.println("a!=b:" +(a!=b));
    	System.out.println("a>=b:" +(a>=b));
    	System.out.println("a<=b:" +(a<=b));
    	System.out.println("a>b:" +(a>b));
    	System.out.println("a<b:" +(a<b));
		
		boolean x=true, y=false;
		System.out.println("\nLogical operator");
	    System.out.println("x&&y:" +(x&&y));
        System.out.println("x||y:" +(x||y));
        System.out.println("!x:" +(!x));
        
        System.out.println("\nBitwise operator");
        System.out.println("a&b:" +(a&b));
        System.out.println("a|b:" +(a|b));
        System.out.println("a^b:" +(a^b));
        System.out.println("~a:" +(~a));
        System.out.println("a<<2:" +(a<<2));
        System.out.println("a>>2:" +(a>>2));
        
        int c=10;
        System.out.println("\nAssignment operator");
        c+=5; System.out.println("c+=5->" +c);
        c-=3; System.out.println("c-=3->" +c );
        c*=2; System.out.println("c*=2->" +c);
        c%=3; System.out.println("c%=3->" +c);
        c/=4; System.out.println("c/=4->" +c);
        
        System.out.println("\nUnary operator");
        int d=10;
        int e=5;
        System.out.println("+a:" +d);
        System.out.println("-b" +e);
        System.out.println("++a:" +(++d));
        System.out.println("++a:" +(d++));
        System.out.println("--b:" +(--e));
        System.out.println("--b:" +(e--));
        
        System.out.println("\n Ternary operator");
        String result = (a>b)? "a is greater" : "b is greater";
        System.out.println("result:" +result);
         
        
        
        
	}

}

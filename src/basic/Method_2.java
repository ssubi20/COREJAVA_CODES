package basic;
public class Method_2 {
	String name2 ()
	{
		String fname="subi";
		String lname="selvan";
		return fname+lname;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_2 obj = new Method_2 ();
		String f=obj.name2();
		System.out.println("with return no parameter");
		System.out.println(f);
		System.out.println(obj.name2());

	}

}

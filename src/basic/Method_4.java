package basic;

public class Method_4 {
	public String meth (String fname,String lname) {
		return fname+lname;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_4 obj=new Method_4();
		String result =obj.meth("SSubi","SSubi");
		System.out.println(result);
		Method_4 obj2 =new Method_4();
		System.out.println(obj2.meth("s" ,"subi"));
		
 
	}

}

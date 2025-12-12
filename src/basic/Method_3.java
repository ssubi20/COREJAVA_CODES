 package basic;

public class Method_3 {
	void meth3(String fname,String lname) {
		System.out.println(fname+lname);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method_3 obj =new Method_3();
		obj.meth3("SUBI" ,"SELVAN");
		Method_3 obj2 =new Method_3();
		obj2.meth3("SUBI","SUBI");
		Method_3 obj3 =new Method_3();
		obj3.meth3(null,null);
		
		

	}

}

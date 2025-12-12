package basic;
class Student{
	private int age=10;
	int age_2 =28;
	public int getAge() {
		return age;
	}
	public void setAge(int newAge) {
		age=newAge;
		
	}
	
}
public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student S=new Student();
		Student B=new Student ();
		System.out.println(S.age_2);
		S.setAge(20);
		B.setAge(200);
		System.out.println(S.getAge ());
		Student S1=new Student();
		System.out.println(B.getAge());
		System.out.println(S1.getAge());

	}

}

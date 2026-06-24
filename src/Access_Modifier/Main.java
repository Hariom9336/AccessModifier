package Access_Modifier;

class Parent{
	protected void display(int a, String b) {
		System.out.println("Hi");
	}
}

class Child extends Parent{
	@Override
	public void display(int b, String c) {
		System.out.println("Hello");
	}
}
public class Main {
	public static void main(String[] args) {
		Child c=new Child();
		c.display(0, null);
	}

}

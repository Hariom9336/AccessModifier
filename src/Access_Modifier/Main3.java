package Access_Modifier;

class Parent2{
	int i=10;
	void display() {
		System.out.println("Hii");
		System.out.println(i);
	}
	void demo() {
		System.out.println("Welcome");
	}
}

class Child2 extends Parent2{
	int i=100;
	@Override
//	void display() {
//		System.out.println("Hello");
//		System.out.println(super.i);
//		System.out.println(i);
//		super.demo();
//	}
	void display() {
		super.display();
	}
}
public class Main3 {
	public static void main(String[] args) {
		Child2 c=new Child2();
		c.display();
	}

}

package Access_Modifier;

class Animal{
	
}
class Tiger extends Animal{
	
}
class Parent1{
	//int i=10;
	Animal display() {
		System.out.println("Hi");
		//System.out.println(i);
		Animal a=new Animal();
		return a;
	}
//	void demo() {
//		System.out.println("Welcome");
//	}
}
class Child1 extends Parent1{
	//int i=100;
	@Override
	Tiger display() {
		System.out.println("Hello");
//		System.out.println(super.i);
//		System.out.println(i);
//		super.demo();
		Tiger t=new Tiger();
		return t;
	}
}
public class Main1 {
	public static void main(String[] args) {
		Child c=new Child();
		c.display(0, null);
	}

}

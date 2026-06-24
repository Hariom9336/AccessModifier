package Access_Modifier;

class P{
//	final float p=3.4f;
	final float P=3.4f;
	int b;
	void display() {
		//p=4;
		System.out.println(P);
	}
}
class C extends P{
	
}
public class Main2 {
	public static void main(String[] args) {
		C c=new C();
		c.display();
	}

}

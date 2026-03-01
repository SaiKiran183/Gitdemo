package oopspractice;
class overload{
	public int eat(int x,int y) {
		return x+y;
	}

	public int eat(int i, int j, int k) {
		return i+j+k;
	}	
}
public class MethodOverloading {
	public static void main(String[] args) {
		overload a=new overload();
		System.out.println(a.eat(1,2));
		System.out.println(a.eat(8,6,7));
	}
}

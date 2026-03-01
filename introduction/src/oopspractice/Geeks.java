package oopspractice;

/*class Animal {
	   void move() {
	       System.out.println("Animal is moving.");
	   }
	   void eat() {
	       System.out.println("Animal is eating.");
	   }
	}
	class frog extends Animal {
	   @Override
	   void move() {
	       System.out.println("Dog is running.");
	   }
	   void bark() {
	       System.out.println("Dog is barking.");
	   }
	}
	public class Geeks {
	   public static void main(String[] args) {
		   frog dog = new frog();
	       dog.move(); // Calls the overridden method in Dog
	       dog.eat(); // Calls the inherited method from Animal
	       dog.bark(); // Calls the method specific to Dog
	   }
	}*/

class Parent {
	   void show() {
	       System.out.println("Parent's show()");
	   }
	}
	class Child extends Parent {
	   @Override
	   void show() {
	       System.out.println("Child's show()");
	   }
	}
	public class Geeks {
	   public static void main(String[] args) {
	       Parent obj1 = new Parent();
	       Parent obj2 = new Child();
	       obj1.show(); // Calls Parent's show()
	       obj2.show(); // Calls Child's show()
	   }
	}
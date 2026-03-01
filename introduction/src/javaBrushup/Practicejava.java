package javaBrushup;
public class Practicejava {
 public static void main(String[] args) {
	
	         int num = 29;
	         if (num == 0 || num == 1) {
	             System.out.println(num + " is not a prime number");
	         } else if (num > 1) {
	             // check for factors
	             for (int i = 2; i < num; i++) {
	                 if (num % i == 0) {
	                     System.out.println(num + " is not a prime number");
	                     return; // factor found, exit early
	                 }
	             }
	             // no factors found
	             System.out.println(num + " is a prime number");
	         }
	     }
	 }

	 
	 
/*public class Practicejava{//fibnocci series
			  public static void main(String[] args) {

			    int n = 10, firstTerm = 0, secondTerm = 1;
			    System.out.println("Fibonacci Series till " + n + " terms:");

			    for (int i = 1; i <= n; ++i) {
			      System.out.print(firstTerm+ ",");

			      // compute the next term
			      int nextTerm = firstTerm + secondTerm;
			      firstTerm = secondTerm;
			      secondTerm = nextTerm;
			    }
	}}
		/*String originalStr = "Hello";//String reversal
		String reversedStr = "";

		for (int i = 0; i < originalStr.length(); i++) {
		  reversedStr = originalStr.charAt(i) + reversedStr;
		}

		System.out.println("Reversed string: "+ reversedStr);
	}
	}

	  }
	}
	
	/*swapping variable value without 3rd variable
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);{
			System.out.println("Enter first number");
		int a=sc.nextInt();
		    System.out.println("Enter second number");
		int b=sc.nextInt();
		
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("The value of a is" +" "+ a);{
		System.out.println("The values of b is" +" "+ b);{
			
		}
	}}}}*/
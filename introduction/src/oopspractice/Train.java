package oopspractice;
class Vehicle {
	  protected String brand = "Ford";        // Vehicle attribute
	  public void honk() {                    // Vehicle method
	    System.out.println("Tuut, tuut!");
	  }
	}

public class Train extends Vehicle {
	  private String modelName = "Express";    // Car attribute
public static void main(String[] args){
	    // Create a myCar object
		  Train myTrain = new Train();

	    // Call the honk() method (from the Vehicle class) on the myCar object
		  myTrain.honk();

	    // Display the value of the brand attribute (from the Vehicle class) and the value of the modelName from the Car class
	    System.out.println(myTrain.brand + " " + myTrain.modelName);
	  }


	}



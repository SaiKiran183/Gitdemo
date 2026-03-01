package introduction;

class Person {
    private int age;
    private String name;

    // Constructor to initialize name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person details
    public void display() {
        System.out.println("I am " + name);
        System.out.println(age + " years old");
    }
}



	

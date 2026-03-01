package oopspractice;

public class Auto{
	String color;
	int Wheels=4;
	int speed=50;
	public void drive() {
		System.out.println("Auto has wheels and color ");
		}
	public void run() {
		System.out.println("Auto runs on good speed ");
	}

public static void main(String[]args) {
	Auto auto=new Auto();
	auto.drive();
	
	System.out.println("runs at a speed of"+" "+auto.speed);
	
	
}}
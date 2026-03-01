package oopspractice;

 interface Animals {
	public void eats();
	public void runs();
	public void walks();
}
class Dog implements Animals{
	public void eats() {
	System.out.println("Animal eats");}
	public void runs() {
	
	System.out.println("Animal runs");}
	public void walks() {
	
	System.out.println("Animal walks");
}}

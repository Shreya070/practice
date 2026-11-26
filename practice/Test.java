package practice;

 class  Animal{
	 public void sound(String s)
	 {
		 System.out.println("Animal");
	 }
 }
 
 class Dog extends Animal{
	 public void sound(int a)
	 {
		 System.out.println("Dog");
	 }
 }
public class Test {
 public static void main(String[] args) {
	Dog a = new Dog();
	a.sound(5);
}
}

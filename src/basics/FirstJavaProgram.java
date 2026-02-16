package basics;


public class FirstJavaProgram {

	static String var2 = "instance variable";
	
	public static void firstMethod() {
		
		int i =10;
		System.out.println("value of i is "+i);	
		
	}

	public static void main(String[] args) {
		System.out.println("Hello World!");
		
		firstMethod();
		System.out.println(var2);
		
	}

}

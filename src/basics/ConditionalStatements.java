package basics;

public class ConditionalStatements {
	
	public static void main(String args[]) {
		
		System.out.println("this is the second java class");	
		
		String str1 = "Hello";
		String str2 = "World!";
		int year = 2030;
		
		System.out.println(str1+ " " + str2 + " " + year);
		
		int a = 100;
		int b = 200;
		
		System.out.println(a + b);
		
		System.out.println(a + b + str1);
		
		System.out.println(str1 + a + b);
		
		if(a > b) {
			System.out.println(" A is greater than B");
		}
		else {
			System.out.println("B is greater.");
		}
		
		ConditionalStatements t1 = new ConditionalStatements();
		
		t1.TestSwitch();
		
	}
	
	public void TestSwitch() {
		char ch  = 'B';
		
		switch (ch) {
			case 'A': 
				System.out.println("value of character is A");
				break;
				
			case 'B': 
				System.out.println("value of character is B");
				break;
				
			case 'C': 
				System.out.println("value of character is C");
				break;
				
			default:
				System.out.println("Please enter correct value.");
		
		}
		
	}

}

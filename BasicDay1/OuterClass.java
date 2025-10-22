package BasicDay1;

// Non-Static Nested Class(Inner Classes) 

public class OuterClass {
	
	String outerClassVariable;
	
	class InnerClass{
		public void innerClassMethodSet() {
			outerClassVariable = "Execute Automation";	
		}
		public void innerClassMethodGet() {
	 System.out.println("The value of outerclassVariable is: " + outerClassVariable);	
			
		}	
	}
}

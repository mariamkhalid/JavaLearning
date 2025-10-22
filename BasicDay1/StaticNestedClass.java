package BasicDay1;

//Static Nested Class

public class StaticNestedClass {

		static String outerClassVariable;
		
		static class InnerClass{
			public void innerClassMethodSet() {
				outerClassVariable = "Execute Automation";	
			}
			public void innerClassMethodGet() {
		 System.out.println("The value of outerclassVariable is: " + outerClassVariable);	
				
			}	
		}
	}
	

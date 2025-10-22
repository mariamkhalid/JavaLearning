package BasicDay1;

public class ConditionalStatements {
	//Calling object in PrimitiveTypes file
    public static void IfStatement(int age) {
    	if(age <= 2){
    	    System.out.println("Infant");
    	    }
    	else if(age <= 8){
    	    
    	    System.out.println("Child");
    	    }
    	else if(age <= 19){
    	    
    	    System.out.println("Teen");
    	    }
    	else{
    	    
    	    System.out.println("Adult");
    	    } 
    }
    
    public static void SwitchStatement(String Extension) {
    	switch(Extension) {
    	case "+92":
    	 System.out.println("Extension of Pakistani Number:");
     	 break;
     	case "+64":
     	 System.out.println("Extension of NZ Number:");
     	 break;
     	case "+1":
        	 System.out.println("Extension of US Number:");
        	 break;
       default:
    	   System.out.println("Extension did not match");
          
    	}
    	
    }
    
    }


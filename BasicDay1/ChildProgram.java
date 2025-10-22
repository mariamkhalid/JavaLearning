package BasicDay1;

public class ChildProgram {
	
	private String childName; // We cannot call this non-static variable inside static method
	
	public static String MyStaticVariable;
	
	ChildProgram(String childName){
		
		this.childName = childName; 
	}
	
	public void MyChildMethod() { // Agr is class ka method private hoga tu user dosri class file mai method call nhi krwa skte  
		
//		MyStaticVariable = null; // We can also access here
		System.out.println("Method from child class: " + childName );
	}
	
	protected static void MyStaticMethod() {
	//	MyStaticVariable = null; // It is accessible here
		System.out.println("Message from MyStaticMethod ");
	}

}

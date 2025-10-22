package BasicDay1;

public class AccessModifiers {
	

public static String CustomStaticvariable; //A static variable can be accessed inside the non static method

public void AccessModifier(){

CustomStaticvariable = "test"; // Accessing static variable inside the non static method
System.out.println(CustomStaticvariable);
}

public static void main(String[] args) {
   // AccessModifiers obj = new AccessModifiers();
   // obj.AccessModifier();  // Calling the public method
	
	// Non-Static Nested Class object call
	
//	OuterClass outerobj = new OuterClass();
//	OuterClass.InnerClass innerobj = outerobj.new InnerClass();
	
//	innerobj.innerClassMethodSet();
//	innerobj.innerClassMethodGet();
	
	//Static Nested Class object call
	
StaticNestedClass.InnerClass innerobject = new StaticNestedClass.InnerClass();
	
	innerobject.innerClassMethodSet();
	innerobject.innerClassMethodGet();
	
	
}
}


package BasicDay1;

import Seleniummockdriver.*;

public class Classes {
	
	public String globalname;// Globalvariable
	public String CNIC; 
	
	// Constructor
	Classes(String globalname,String CNIC){   
			
	this.globalname = globalname; // Initialize globalvariable
	this.CNIC = CNIC; // Initialize CNIC
}
    // Method
	public static void main(String[] args) {
		
//		// Instance of the class in Java
//		Classes program = new Classes();
//		program.MyCustomMethod("Passing an argument as string");
//		
//       // Creating an instance of another class file
//		ChildProgram childprog = new ChildProgram("Mariam");  // We can take the access of child class file if its method is public
//	    childprog.MyChildMethod();
//	
//		
		ChildProgram.MyStaticMethod(); // Class directly calling a static method without creating instance of a class
        Classes.MyCustomMethod();
        Child.Mymethod();
		// Instance of WebDriver.java file
	    ChromeDriver chromeDriver = new ChromeDriver();
	    chromeDriver.open("Chrome");
	    chromeDriver.readerView();
	    chromeDriver.navigate("Chrome");
	    
	    // Method Overloading
	    var chromeDetails = chromeDriver.open("Chrome", 104); // Returning overloading parameters from open method WebDriver.java file which is super/base class
	    System.out.println("The formatted browser details are: " + chromeDetails); // Storing return type using var variable
	    
		// Instance of FirefoxDriver.java file
	    FirefoxDriver firefoxDriver = new FirefoxDriver();
	    firefoxDriver.open("Firefox");
	    firefoxDriver.navigate("Firefox"); // It will provide override output from super/base class 
	
	    
	}
	
	public static void MyCustomMethod() {
  // globalname = "Myname"; // It is working as Last in first out method 
	//System.out.println(myArgs); 
	System.out.println("Global name is: Mariam " );
	System.out.println("CNIC is: 42201-09782680");	
	}
	
	public class innerclass{
		
		
	}

}

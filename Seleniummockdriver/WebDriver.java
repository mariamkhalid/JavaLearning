package Seleniummockdriver;

// Super/base Class
public class WebDriver {
	
	// Opens the browser
	public void open(String browserName) { // Calling object in Classes.java file
		
	  System.out.println("Opening the browser: " + browserName);
	}
	
	// Method overloading
	// Using same method name for overloading across same class file
	
	public void open(int browserVersion) { // Same method name different type for method overloading
		  System.out.println("Opening the browserVersion: " + browserVersion);
			}
	
	
	// Method overloading
	// Using same method name for overloading
	public String open(String browserName, int browserVersion) { // Passing multiple parameters to return a value
		
		  System.out.println("Opening the browser: " + browserName + " with version: " + browserVersion);  // Calling object in Classes.java file
		  
		  return browserName + " : " + browserVersion;
		}
	
	
    // Navigation of URL
	public void navigate(String url) {
		
		  System.out.println("Navigating to URL : " + url);
		}
	
	
	// Close the browser
	public void close(String browserName) {
		
		  System.out.println("Closing the browser: " + browserName);
		}
	
	
	

}

package Seleniummockdriver;

public class FirefoxDriver extends WebDriver{
	
	// Fire fox utilizes GeckoDriver (formerly known as the Fire fox driver) for WebDriver
	
	// Fire fox driver specific functionality
	
	
	// Opening the browser
	
	
	// Navigating to the URL
	@Override
	public void navigate(String url) {
		
		  super.navigate("http://www.google.com"); // super can also be used for base case calling
		  System.out.println("Navigating to URL for firefox specific browsers : " + url);
		}
	
	
	// Closing the browser

}

package week3.day2;

public class InheritanceBrowsers {
	
	// create two variables
	String browserName = "Chrome";
	float browserVersion = 100.2f;
	
	// create three methods
	public void openURL() {
		System.out.println("Open URL in " + browserName);
	}
	
	public void closeBrowser() {
		System.out.println("Close the " + browserName + " browser");
	}
	
	public void navigateBack() {
		System.out.println("Navigate back in " + browserName);
	}
	// main method to execute the program
	
public static void main(String[] args) {
	
	InheritanceBrowsers browser = new InheritanceBrowsers();
	browser.openURL();
	browser.navigateBack();
	browser.closeBrowser();
	}

}

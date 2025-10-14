package week3.day2;

public class Chrome extends InheritanceBrowsers {
	
	// Define openIncognito() and clearCache() methods in Chrome class
	
	public void openIncognito() {
		System.out.println("Open Incognito mode in Chrome browser");
	}
	
	public void clearCache() {
		System.out.println("Clear cache in Chrome browser");
	}
	
    public static void main(String[] args) {
    	
    	Chrome chrome = new Chrome();
    			chrome.openURL();
    			chrome.navigateBack();
    			chrome.closeBrowser();
		        chrome.openIncognito();
		        chrome.clearCache();
		

	}

}

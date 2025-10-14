package week3.day2;

public class Safari extends Chrome {
	
	private void enableExtension() {
		System.out.println("Enable extension in Safari browser");
	}
	
	private void disableExtension() {
		System.out.println("Disable extension in Safari browser");
	}

	public static void main(String[] args) {
		
		Safari safari = new Safari();
		safari.openURL();
		safari.navigateBack();
		safari.closeBrowser();
		safari.openIncognito();
		safari.clearCache();
		safari.enableExtension();
		safari.disableExtension();

	}

}

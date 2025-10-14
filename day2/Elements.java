package week3.day2;

public class Elements extends ButtonandTextField{
	
	// Define click() and sendKeys() methods in Elements class
	
	public void click() {
		System.out.println("Click on the element");
	}
	
	public void sendKeys() {
		System.out.println("Send keys to the element");
	}

	public static void main(String[] args) {
		
		Elements elements = new Elements();
		elements.click();
		elements.sendKeys();
		
		ButtonandTextField buttonandtextfield = new ButtonandTextField();
		buttonandtextfield.clickButton();
		buttonandtextfield.enterText();
		

	}

}

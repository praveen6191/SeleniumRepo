package week3.day2;

public class CheckBoxButton extends ButtonandTextField{
	
	// Define check() and uncheck() methods in CheckBoxButton class
	
	public void check() {
		System.out.println("Check the checkbox");
	}
	
	public void uncheck() {
		System.out.println("Uncheck the checkbox");
	}
	

	public static void main(String[] args) {
				
		CheckBoxButton checkbox = new CheckBoxButton();
		checkbox.click();
		checkbox.sendKeys();
		checkbox.check();
		checkbox.uncheck();
		

	}

}

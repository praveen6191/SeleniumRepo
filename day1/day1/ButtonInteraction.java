package week3.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.safari.SafariDriver;

public class ButtonInteraction {

	public static void main(String[] args) {
		
	
		  // Launch the Safari browser
        SafariDriver driver = new SafariDriver();
        driver.get("http://www.leafground.com/pages/Button.html");
        driver.manage().window().maximize();
	
		
		
        driver.findElement(By.xpath("//span[text()='Click']")).click();
		
		String pageTitle = driver.getTitle();
		
		if (pageTitle.equals("Dashboard")) {
		
			System.out.println("Page Title verified:"+pageTitle);
		}
		else {
			System.out.println("Page title not verified");
		}
		
		//Go back to the Button page
		driver.navigate().back();
		
		//verify the Confirm button is disabled
		WebElement buttonConfirm=driver.findElement(By.xpath("//span[text()='Disabled']/parent::button"));
		boolean isEnabled = buttonConfirm.isEnabled();
		System.out.println("Confirm if the button is disabled:"+isEnabled);
		
		//Find the position of the button with text submit
		
		WebElement submitButtonPosition = driver.findElement(By.xpath("//span[text()='Submit']/parent::button"));
		System.out.println(submitButtonPosition.getLocation());
		
		
		//Find the color of the save button
		WebElement saveButtoncolor = driver.findElement(By.xpath("//span[contains(text(),'Save')]/parent::button"));
		System.out.println(saveButtoncolor.getCssValue("background-color"));
		
		//Find the height and width of the save button
		
		WebElement saveButton = driver.findElement(By.xpath("//span[contains(text(),'Save')]/parent::button"));
		int height = saveButton.getSize().getHeight();
		int width = saveButton.getSize().getWidth();
		
		System.out.println("The height of the save button:"+height);
		
		System.out.println("The width of the save button:"+width);
		
		
		driver.close();
		
	}

}

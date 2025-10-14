package week3.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

public class RadioButton {

	public static void main(String[] args) {
		
		SafariOptions options = new SafariOptions();
		options.setUseTechnologyPreview(true);
		
		
		SafariDriver driver = new SafariDriver(options);
		driver.get("http://leafground.com/pages/radio.html");
		
		// add implicit wait
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
		//Selecting the browser radio button
		
		driver.findElement(By.xpath("//input[@id='yes']")).click();
		boolean selected = driver.findElement(By.xpath("//input[@id='yes']")).isSelected();
		System.out.println("The browser radio button is selected: " + selected);
		
		driver.findElement(By.xpath("//input[@id='yes']")).click();
		boolean unselected = driver.findElement(By.xpath("//input[@id='yes']")).isSelected();
		System.out.println("The browser radio button is selected: " + unselected);
		
		// Identify the radio button that is initially selected by default
		
		boolean defaultSelected = driver.findElement(By.xpath("//input[@id='Checked']")).isSelected();
		System.out.println("The default selected radio button is: " + defaultSelected);
		driver.quit();
		
		// Check and select the age group (21-40 Years) if not already selected
		
		driver.findElement(By.xpath("//input[@value='1']")).click();
		boolean ageSelected = driver.findElement(By.xpath("//label[text()='21-40 Years']")).isSelected();
		System.out.println("The age group 21-40 is selected: " + ageSelected);
		driver.quit();
		
	}

}

package week3day4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ImplementingListInterface {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.className("desktop-searchBar")).sendKeys("bags", Keys.ENTER);
		driver.findElement(By.xpath("//label[normalize-space(text())='Men']")).click();
		driver.findElement(By.xpath("//label[contains(.,'Laptop Bag(4160)')]")).click();
		
		// Print the count of the items found
		String items = driver.findElement(By.className("title-count")).getText();
		System.out.println("The count of the items found: " + items);

		// Get the list of brands of the products displayed on the page and print the list
		
		List<WebElement> brands = driver.findElements(By.className("product-brand"));
		System.out.println("List of product brands displayed on the page:");
		
		for (WebElement brand : brands) {
		    System.out.println("- " + brand.getText());
		}

		// Get the list of product names (bags) and print them
		
		List<WebElement> productNames = driver.findElements(By.className("product-product"));
		System.out.println("\nList of product names (bags):");
		
		for (WebElement product : productNames) {
		    System.out.println("- " + product.getText());
		}

	}

}

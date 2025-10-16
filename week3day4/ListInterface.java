package week3day4;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public final class ListInterface {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phones",Keys.ENTER);
		
	List<WebElement> elements = driver.findElements(By.className("a-price-whole"));
		
		int size = elements.size();
		System.out.println(size);
		
		// Find the lowest price from the list of phones
		
		int min = Integer.MAX_VALUE;
		for (int i = 0; i < size; i++) {
			String text = elements.get(i).getText();
			String replaceAll = text.replaceAll(",", "");
			int parseInt = Integer.parseInt(replaceAll);
			
			if (parseInt < min) {
				min = parseInt;
				System.out.println("The lowest price of phone is: " + min);
				
				
			
			}
			
			
		}
		

	}
}
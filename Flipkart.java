package assignment;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");

		driver.findElement(By.name("q")).sendKeys("Bluetooth Speakers",Keys.ENTER);
		
		driver.findElement(By.xpath("//div[text()='Brand']")).click();
		
		driver.findElement(By.xpath("//div[text()='boAt']")).click();
		Thread.sleep(3000);

		WebElement h = driver.findElement(By.xpath("//div[contains(text(),'4★ & above')]"));
		h.click();
		Thread.sleep(3000);
		
		WebElement s = driver.findElement(By.xpath("//div[contains(text(),'Price -- Low to High')]"));
		s.click();
		Thread.sleep(3000);
		
        WebElement firstProduct = driver.findElement(By.xpath("//a[@title=\"boAt Stone 110, 15 Hrs Playback, TWS Connectivity, Compact Design 3 W Bluetooth Speaker\"]"));
        Thread.sleep(3000);

        firstProduct.sendKeys(Keys.CONTROL, Keys.RETURN);
        
        Set<String> a = driver.getWindowHandles();

        System.out.println(a);

        Iterator<String> H = a.iterator();

        H.next();

        String windows2 = H.next();

        driver.switchTo().window(windows2);
        
        List<WebElement> offers = driver.findElements(By.xpath("//span[text()='Available offers']/ancestor::div//li"));

        System.out.println("Offers Count = " + offers.size());
        
        WebElement cart = driver.findElement(By.xpath("//div[contains(text(),'Add to cart')]"));
		cart.click();
		Thread.sleep(3000);
		  
		driver.get("https://www.flipkart.com/viewcart");
		
  }
	
}
		
    

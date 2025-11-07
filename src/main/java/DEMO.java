import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DEMO {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		 driver.get("https://www.flipkart.com");
		  
		  // method1,2:--sendKeys(), submit() 
		  WebElement searchBox =driver.findElement(By.name("q"));
		  searchBox.sendKeys("Puma"); //
		  searchBox.submit();
   //xyz

	}

}

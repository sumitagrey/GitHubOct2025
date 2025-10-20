package SeleniumGithub;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleVerification {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
        WebElement gValues=	driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        gValues.sendKeys("Flipkart");
        driver.findElement(By.xpath("//div[@jsmodel='b5W85 vNzKHd']")).click();
    	Thread.sleep(1000);
    	//locating first button using preceding
     //   driver.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']/center/input[@class='RNmpXc']/preceding::input[1]")).click();
       
    	//locating first button using following-sibling::input
      driver.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']/center/input[@class='gNO89b']/following-sibling::input")).click();
        
        
	}

}

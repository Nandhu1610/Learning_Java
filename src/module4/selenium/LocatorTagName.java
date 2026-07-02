package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorTagName 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("8248269536");
		WebElement password=driver.findElement(By.name("pass"));
		password.sendKeys("Nandhiniram@123");
		WebElement loginbutton=driver.findElement(By.tagName("button"));
		loginbutton.click();

	}

}

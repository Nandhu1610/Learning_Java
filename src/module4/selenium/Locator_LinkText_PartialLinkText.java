package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_LinkText_PartialLinkText
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		//LinkText
		driver.get("https://www.google.com/");
		WebElement e1=driver.findElement(By.linkText("About"));
		e1.click();
		
		//PartialLinkText
		driver.get("https://www.google.com/");
		WebElement e2=driver.findElement(By.partialLinkText("Sto"));
		e2.click();
	}

}

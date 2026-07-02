package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_RelativeXpath 
{
	public static void main(String[] args) 
	{
		 ChromeDriver driver=new ChromeDriver();
         driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
         WebElement e1=driver.findElement(By.xpath("//input[@name='username']"));
         e1.sendKeys("Nandhini");
         
         driver.get("https://www.amazon.in/ref=nav_logo");
         WebElement e5=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
         e5.sendKeys("wireless keyboard" + Keys.ENTER);
         
         driver.get("https://www.facebook.com/");
         WebElement e2=driver.findElement(By.xpath("//input[@name='email']"));
         e2.sendKeys("8248269536");
         WebElement e3=driver.findElement(By.xpath("//input[@name='pass']"));
         e3.sendKeys("hahd");
         WebElement e4=driver.findElement(By.xpath("//button"));
         e4.click();
	}

}

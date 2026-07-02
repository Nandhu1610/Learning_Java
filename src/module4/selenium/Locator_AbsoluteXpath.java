package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_AbsoluteXpath 
{
	public static void main(String[] args) 
	{
		 ChromeDriver driver=new ChromeDriver();
         driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
         WebElement e1=driver.findElement(By.xpath("(/html/body/input)[1]"));
         e1.sendKeys("Manish");
         WebElement e2=driver.findElement(By.xpath("((/html/body/form)[2]/input)[1]"));
         e2.click();
         WebElement e3=driver.findElement(By.xpath("/html/body/select"));
         e3.click();
	}

}

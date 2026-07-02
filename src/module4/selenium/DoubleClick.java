package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://grotechminds.com/registeration-form/");
		driver.manage().window().maximize();
		WebElement name=driver.findElement(By.xpath("//input[@id=\"firstName\"]"));
		name.sendKeys("Ram");
		Actions a1=new Actions(driver);
		a1.doubleClick(name).perform();
		name.sendKeys(Keys.CONTROL+"c");
		WebElement lastname=driver.findElement(By.xpath("//input[@id=\"lastName\"]"));
		lastname.sendKeys(Keys.CONTROL+"v");
		driver.close();
	}

}

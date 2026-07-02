package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hoverover 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.amazon.in/ref=nav_logo");
        driver.manage().window().maximize();
        WebElement e1=driver.findElement(By.xpath("//span[text()='Prime']")); //or (By.xpath("//span[.='Prime']"))
        Actions a1=new Actions(driver);//to invoke parameterized cons
        a1.moveToElement(e1).perform();
        driver.close();
	}

}

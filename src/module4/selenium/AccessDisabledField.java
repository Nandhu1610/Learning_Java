package module4.selenium;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class AccessDisabledField 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
        driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement e1=driver.findElement(By.id("121"));
                
        JavascriptExecutor js=driver;
        js.executeScript("arguments[0].removeAttribute('disabled')", e1);
        Thread.sleep(3000);
        e1.sendKeys("Nandhini");
	}

}

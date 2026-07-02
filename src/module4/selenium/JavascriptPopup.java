package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptPopup 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
        driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
        Thread.sleep(3000);
        driver.switchTo().alert().accept();
        //or
        //driver.switchTo().alert().dismiss();
        WebElement e1=driver.findElement(By.xpath("(/html/body/input)[1]"));
        e1.sendKeys("Nandhini");
	}

}

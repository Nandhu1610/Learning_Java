package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
        driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
        WebElement e1=driver.findElement(By.xpath("(/html/body/input)[1]"));
        System.out.println(e1.isDisplayed());
        System.out.println(e1.isEnabled());
        if(e1.isDisplayed() && e1.isEnabled())
        {
        	e1.sendKeys("Nandhini");
        }
        else
        {
        	System.out.println("Cant Perform on any such componnet which is either not present or not enabled");
        }
        WebElement e2=driver.findElement(By.name("lname"));
        if(e2.isDisplayed() && e2.isEnabled())
        {
        	e2.sendKeys("Ram");
        }
        else
        {
            System.out.println("Cant Perform on any such componnet which is either not present or not enabled");
        }
        WebElement e3=driver.findElement(By.id("123"));
        if(e3.isSelected())
        {
        	System.out.println("Since its already selected, Lets Move on");
        }
        else
        {
        	e3.click();
        }
	}
}

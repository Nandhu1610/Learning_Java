package module4.selenium;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class ScrollUpandDown 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	    driver.navigate().refresh();
	    driver.manage().window().maximize();
        WebElement e1=driver.findElement(By.xpath("//h5[text()='Amazon Web Services']"));
        Point p1=e1.getLocation();
        int x=p1.getX();
        int y=p1.getY();
        System.out.println(x);
        System.out.println(y);
        JavascriptExecutor js=driver;
        js.executeScript("window.scrollBy(0,"+y+")");
//      Thread.sleep(3000);
//      js.executeScript("window.scrollBy(0,-1000)");
	}

}

package module4.selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Iframe 
{
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hdfcbank.com/");
		driver.manage().window().maximize();
		WebElement login=driver.findElement(By.xpath("//button[@ng-mouseover=\"mainctrl.login();\"]"));
		Actions a1=new Actions(driver);
		a1.moveToElement(login).perform();
		WebElement e1=driver.findElement(By.linkText("NetBanking"));
		e1.click();
		Set<String> ids=driver.getWindowHandles();
		Iterator<String> id=ids.iterator();
		String parentid=id.next();
		String childid=id.next();
		System.out.println(parentid);
		System.out.println(childid);
		driver.switchTo().window(childid);
		Thread.sleep(3000);
		WebElement iframe=driver.findElement(By.name("login_page"));
		driver.switchTo().frame(iframe);
		WebElement userid=driver.findElement(By.name("fldLoginUserId"));
		userid.sendKeys("65464654");
	}

}

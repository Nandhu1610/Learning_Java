package assignments;

//Call Static Methods inside the main method

public class Assignment3 
{
	static void launchBrowser()
	{
		System.out.println("Browser is launched successfully");
	}
	
	static void maximizeBrowser()
	{
		System.out.println("Browser is maximized");
	}
	
	static void exitBrowser()
	{
		System.out.println("Browser is closed");
	}
	
	public static void main(String[] args) 
	{
		launchBrowser();
		maximizeBrowser();
		exitBrowser();
	} 
}

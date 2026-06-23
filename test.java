package testing1;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class test {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver =new ChromeDriver();
		String url="https://Amazon.in";
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String title=driver.getTitle();
		System.out.println(title);
		WebElement searchBox=driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys("sunscreen");
		WebElement searchButton=driver.findElement(By.id("nav-search-submit-button"));
		searchButton.click();
		//driver.quit();
	} 

}

package seleniumMarathon;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class amazon {

	public static void main(String[] args) throws InterruptedException {
		//		01) Launch Chrome 
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//		02) Load https://www.amazon.in/  and implicitlyWait
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//	03) Type "Bags for boys" in the Search box
		String searchfor = "Bags for Boys";
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(searchfor);
		driver.findElement(By.id("nav-search-submit-button")).click();

		//	04) Print the total number of results (like 50000)
		WebElement totalresult= driver.findElement(By.xpath("//*[@id=\"search\"]/span/div/h1/div/div[1]/div/div/div[2]/h2/span[1]"));
		System.out.println(totalresult.getText() +" " + searchfor);

		//	05) Select the first 2 brands in the left menu
		driver.findElement(By.xpath("//*[@id=\"p_123/418063\"]/span/a/span")).click();
		driver.findElement(By.xpath("//*[@id=\"p_123/648962\"]/span/a/span")).click();

		//	06) Choose New Arrivals (Sort)
		WebElement sortDDL = driver.findElement(By.id("s-result-sort-select"));
		Select sorting = new Select(sortDDL);
		sorting.selectByVisibleText("Newest Arrivals");


		//	07) Print the first resulting bag info (name, discounted price)
		String bagName = driver.findElement(By.xpath("//div[@data-cy='title-recipe']//a")).getText();
		String bagPrice = driver.findElement(By.xpath("//span[@class='a-price-whole']")).getText();

		System.out.println("Name : " + bagName);
		System.out.println("Price : " + bagPrice);
		//	08) Get the page title and close the browser(driver.close())
		System.out.println("Current Page Tittle : " + driver.getTitle());

		driver.quit();
	}

}

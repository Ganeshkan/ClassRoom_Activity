package seleniumMarathon;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Tatacliq {

	public static void main(String[] args) throws InterruptedException, IOException {
		ChromeDriver driver = new ChromeDriver();
		//1. Load the url as https://www.tatacliq.com/
		driver.get("https://www.tatacliq.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		driver.findElement(By.id("moe-dontallow_button")).click();

		//2. MouseHover on 'Brands'
		Actions action = new Actions(driver);
		WebElement Brands = driver.findElement(By.xpath("//div[text()='Brands']"));
		action.moveToElement(Brands).perform();

		//3. MouseHover on 'Watches & Accessories'
		WebElement watch = driver.findElement(By.xpath("//div[text()='Watches & Accessories']"));
		action.moveToElement(watch).perform();

		//4. Choose the first option from the 'Featured brands'.
		WebElement featuredBrands = driver.findElement(By.xpath("//div[text()='Casio']"));
		action.moveToElement(featuredBrands).click().perform();

		//5. Select sortby: New Arrivals
		driver.findElement(By.className("SelectBoxDesktop__hideSelect")).click();
		Select sortby = new Select(driver.findElement(By.className("SelectBoxDesktop__hideSelect")));
		sortby.selectByIndex(3);

		//6. choose men from catagories filter.
		driver.findElement(By.xpath("//div[text()='Men']//parent::div")).click();

		//7. print all price of watches
		Thread.sleep(2000);
		List<WebElement> allPrice =  driver.findElements(By.xpath("//div[@class='ProductDescription__priceHolder']//h3"));
		System.out.println("All price List of Watch:");
		for(WebElement price:allPrice) {
			System.out.println(price.getText());
		}
		String price = allPrice.get(0).getText();

		//8. click on the first resulting watch.
		System.out.println(driver.findElement(By.xpath("(//h2[@class='ProductDescription__description  '])[1]")).getText());
		driver.findElement(By.xpath("(//div[@class='ProductModule__dummyDiv'])[1]")).click();

		//9. compare two price are similar  
		Set<String> window = driver.getWindowHandles();
		List<String> windows = new ArrayList<String>(window);
		driver.switchTo().window(windows.get(1));

		String price1= driver.findElement(By.xpath("//div[@class='ProductDetailsMainCard__price']//h3")).getText();
		if(price1.contains(price)) {
			System.out.println("price are similar");
		}else {
			System.out.println("price not Similar");
		}

		//10. click Add to cart and get count from the cart icon.
		driver.findElement(By.xpath("//span[text()='ADD TO BAG']")).click();
		System.out.println("Cart Count: " +driver.findElement(By.xpath("//span[@class='DesktopHeader__cartCount']")).getText());

		//11. Click on the cart
		driver.findElement(By.className("DesktopHeader__myBagShow")).click();

		//12. Take a snap of the resulting page. 
		TakesScreenshot ts = (TakesScreenshot) driver;
		File SrcFile =ts.getScreenshotAs(OutputType.FILE);
		File desFile = new File("C:/Users/kanna/eclipse-workspace/ClassRoom_Activity/target/screenshots/resultingpage.png");
		FileUtils.copyFile(SrcFile, desFile);

		//13. Close All the opened windows one by one.
		driver.close();
		driver.switchTo().window(windows.get(0));
		driver.close();
	}

}

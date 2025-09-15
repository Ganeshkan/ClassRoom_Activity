package week3.day3;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Amazon {

	public static void main(String[] args) {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("phones");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();

		List<WebElement> priceList = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		List<Integer> phonePrices=new ArrayList<Integer>();

		for(WebElement list:priceList ) {
			String priceText = list.getText().replaceAll("[^0-9]", ""); // remove commas
			if (!priceText.isEmpty()) { 
				// avoid blank entries
				phonePrices.add(Integer.parseInt(priceText));
			}
		}
		System.out.println("All mobile price:" + phonePrices);
		Collections.sort(phonePrices);
		System.out.println("Price in ascending order" + phonePrices);
		System.out.println("lowest price: " + phonePrices.get(0));
		driver.quit();
	}
}

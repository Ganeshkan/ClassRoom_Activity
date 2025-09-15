package seleniumMarathon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.sukgu.Shadow;

public class Orderingmobile {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver(); 
//		1. Launch ServiceNow application
		driver.get("https://dev355356.service-now.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
//		2. Login with valid credentials username as admin and password 
		driver.findElement(By.xpath("//input[@id='user_name']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@id='user_password']")).sendKeys("u-pN7/dGjKC4");
		driver.findElement(By.xpath("//button[@id='sysverb_login']")).click();
		Thread.sleep(5000);
		
//		3. Click-All Enter Service catalog in filter navigator and press enter or Click the ServiceCatalog
		Shadow shadow = new Shadow(driver);
		shadow.findElementByXPath("//div[text()='All']").click();
		shadow.findElementByXPath("//input[@id='filter']").sendKeys("service catalog");
		Thread.sleep(2000);
		shadow.findElementByXPath("//a[@aria-label='Service Catalog']").click();
		Thread.sleep(2000);
		
//		4. Click on  mobiles
		WebElement frame1 = shadow.findElementByXPath("//iframe[@title='Main Content']");
		driver.switchTo().frame(frame1);
		driver.findElement(By.xpath("(//div[@class='homepage_category_only'])[8]")).click();
		
//		5. Select Apple iphone13pro
		driver.findElement(By.xpath("//strong[text()='Apple iPhone 13 pro']")).click();
		
//		6. Choose yes option in lost or broken iPhone
		driver.findElement(By.xpath("//input[@value='yes']//parent::span")).click();
		
//		7. Enter phonenumber as 99 in original phonenumber field
		driver.findElement(By.xpath("//input[@id='IO:4afecf4e9747011021983d1e6253af34']")).sendKeys("99");
		
//		8. Select Unlimited from the dropdown in Monthly data allowance
		WebElement dataAllowance = driver.findElement(By.xpath("//select[@name='IO:ff1f478e9747011021983d1e6253af68']"));
		dataAllowance.click();
		Select monthlyDataAllowance = new Select(dataAllowance);
		monthlyDataAllowance.selectByIndex(2);
		
//		9. Update color field to SierraBlue and storage field to 512GB
		driver.findElement(By.xpath("//label[text()='Sierra Blue']")).click();
		driver.findElement(By.xpath("//label[text()='512 GB [add $300.00]']")).click();
		
//		10. Click on Order now option
		driver.findElement(By.xpath("//button[@id='oi_order_now_button']")).click();
		
//		11. Verify order is placed and copy the request number
		System.out.println("Request Number : "+ driver.findElement(By.xpath("//a[@id='requesturl']//b")).getText());
		
//		12.Take a Snapshot of order placed page 

	}

}

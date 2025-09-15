package seleniumMarathon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PvrCiminas {

	public static void main(String[] args) throws InterruptedException {
//		1) Launch the Browser
		ChromeOptions Option = new ChromeOptions();
		Option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
//		2) Load the Url "https://www.pvrcinemas.com/"
		driver.get("https://www.pvrcinemas.com/");
		
//		3) Choose Your location as "Chennai" (sometimes it will be located automatically)
		driver.findElement(By.xpath("(//span[@class='p-dropdown-label p-inputtext p-placeholder'])[1]")).click();
		driver.findElement(By.xpath("(//span[text()='Chennai'])[3]")).click();
		
//		4) Click on Cinema under Quick Book
		driver.findElement(By.xpath("//span[text()='Cinema']")).click();
		
//		5) Select Your Cinema
		WebElement selectCinemaDropdown=driver.findElement(By.xpath("//span[text()='Select Cinema']"));
		selectCinemaDropdown.click();
		driver.findElement(By.xpath("//span[text()='INOX Chennai Citi Centre,Dr. R. K. Salai Chennai']")).click();

//		6) Select Your Date as Tomorrow
		driver.findElement(By.xpath("//span[contains(text(),'Tomorrow')]")).click();
		
//		7) Select Your Movie
		driver.findElement(By.xpath("//li//span[text()='COOLIE']")).click();
		
//		8) Select Your Show Time
		driver.findElement(By.xpath("//li//span[text()='12:40 PM']")).click();
		
//		9) Click on Book Button 
		driver.findElement(By.xpath("(//span[text()='Book']//parent::button)[4]")).click();
		
//		10) Click Accept on Term and Condition
		driver.findElement(By.xpath("//button[text()='Accept']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Accept']")).click();
		
//		11) Click any one available seat
		driver.findElement(By.xpath("//tr[4]//td//span[text()='12']")).click();
		
//		12) Click Proceed Button
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
		
//		13) Print the Seat info under book summary
		Thread.sleep(1000);
		WebElement seatInfo= driver.findElement(By.className("seat-number"));
		System.out.println("Seat number :  "+ seatInfo.getText());
		
//		14) Print the grand total under book summary
		WebElement grandTotal= driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div[2]/div/div[7]/div/div/div/h6[2]/span"));
		System.out.println("Grand Total :  "+ grandTotal.getText());
		
//		15) Click Proceed and Continue Button
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		Thread.sleep(1000);

//		16) Close the popup
		driver.findElement(By.xpath("(//i[@class='pi pi-times']//parent::span)[2]")).click();
		
//		17) Print Your Current Page title
		System.out.println("Page Title : "+driver.getTitle());;
		
//		18) Close Browser
		driver.close();
	}

}

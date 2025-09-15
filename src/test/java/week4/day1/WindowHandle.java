package week4.day1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class WindowHandle {

	public static void main(String[] args) {
		//Launch Browser
		ChromeOptions option = new ChromeOptions();
		option.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(option);
		//Maximize window
		driver.manage().window().maximize();
		//Implicit
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Launch Url
		driver.get("https://www.irctc.co.in/");
		//Click Ok button in Alert
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		//Click Flight
		driver.findElement(By.xpath("//a[text()=' FLIGHTS ']")).click();
		//get all the windows
		Set<String> Windows = driver.getWindowHandles();
		//convert set into list
		List<String> listWindow=new ArrayList<String>(Windows);
		//switch 
		driver.switchTo().window(listWindow.get(1));
		//retreive the address
		System.out.println(driver.getTitle());
		//Switch to parent window
		driver.switchTo().window(listWindow.get(0));
		System.out.println(driver.getTitle());
		driver.close();
	}

}

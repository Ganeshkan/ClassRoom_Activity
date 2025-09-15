package week2.day4;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
public class CreateLead {
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions(); 
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options); //Initialize the Webdriver(ChromeDriver)
		driver.get("http://leaftaps.com/opentaps/control/main");// load  the Url
		driver.manage().window().maximize();// Maximize the browser window.
		driver.getTitle();
		//Enter a username and password.
		driver.findElement(By.id("username")).sendKeys("demosalesmanager");
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		//Click the "Login" button. 
		driver.findElement(By.className("decorativeSubmit")).click();
		//Click on the "CRM/SFA" link. 
		driver.findElement(By.partialLinkText("CRM/SFA")).click();
		//Click on the "Leads" tab. 
		driver.findElement(By.partialLinkText("Leads")).click();
		//Click on the "Create Lead" button. 
		driver.findElement(By.partialLinkText("Create Lead")).click();
		//Enter a FirstName. 
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys("Ganesh");
		//Enter a LastName. 
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("kumar");
		//Enter a CompanyName. 
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("Testleaf");
		//Select Employee in the source dropdown (using index) 
		WebElement sourceDDL = driver.findElement(By.id("createLeadForm_dataSourceId"));
		sourceDDL.click();
		Select source = new Select(sourceDDL);
		source.selectByIndex(4);
		//Select Automobile in the Marketing Campaign (using visibleText) 
		WebElement marketingcampaignDDL = driver.findElement(By.id("createLeadForm_marketingCampaignId"));
		marketingcampaignDDL.click();
		Select marketingcampaign = new Select(marketingcampaignDDL);
		marketingcampaign.selectByVisibleText("Automobile");
		//Select Corporation in Ownership (using value)
		WebElement  ownershipDDL= driver.findElement(By.id("createLeadForm_ownershipEnumId"));
		ownershipDDL.click();
		Select ownership = new Select(ownershipDDL);
		ownership.selectByValue("OWN_CCORP");
		//Click create lead
		driver.findElement(By.name("submitButton"));
		//Verify the title of the current web page
		System.out.println(driver.getTitle());
		//lose browser
		driver.close();


	}

}

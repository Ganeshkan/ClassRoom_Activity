package week3.day1;

public class Browser extends Chrome{
	static String browserName = "chrome";
	static float browserVersion = 10.09f;

	public static void main(String[] args) {
		Browser browser = new Browser();
		System.out.println(browserName +" " + browserVersion);
		browser.openIncognito();
		browser.openURL();
		browser.fullScreenMode();
		browser.readerMode();
		browser.takeSnap();
		browser.navigateBack();
		browser.clearCache();
		browser.closeBrowser();

	}

	public void openURL() {
		System.out.println("url opened");
	}

	public void closeBrowser() {
		System.out.println("browser closed");
	}
	public void navigateBack() {
		System.out.println("Navigted Back");
	}


}

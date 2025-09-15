package week2.day1;

public class Browser {


	String launchBrowser(String browserName){
		System.out.println( browserName +" Browser launched successfully");
		return browserName;
	}
	void loadUrl(){
		System.out.println("Application url loaded successfully");
	}

	public static void main(String[] args) {
		Browser obj1 = new Browser();
		obj1.launchBrowser("Edge");
		obj1.loadUrl();
	}

}

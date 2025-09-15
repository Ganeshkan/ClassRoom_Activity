package week3.day1;

public class Overriding extends Overloading{
	
	public static void main(String[] args) {
		Overriding  overRiding = new Overriding();
		overRiding.reportStep("Method overriding", "yes");
		overRiding.reportStep("method Overloading", "yes", true);
	}
	public void reportStep(String msg, String status) {
		System.out.println( "Message:" + msg + " Status:" + status);
	}
	public void reportStep(String msg,String status, boolean snap ) {
		System.out.println( "Message:" + msg + " Status:" + status + " snap:" + snap);
	}
}

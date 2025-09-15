package week3.day1;

public class Overloading {

	public void reportStep(String msg, String status) {
		System.out.println( "Message:" + msg + " Status:" + status);
	}
	public void reportStep(String msg,String status, boolean snap ) {
		System.out.println( "Message:" + msg + " Status:" + status + " snap:" + snap);
	}

	
}

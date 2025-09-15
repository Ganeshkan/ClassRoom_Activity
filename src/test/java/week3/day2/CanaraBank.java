package week3.day2;

public abstract class CanaraBank implements Payments{

	@Override
	public void cashOnDelivery() {
		System.out.println("cash on Delivery");
		
	}

	@Override
	public void upiPayments() {
		System.out.println("upi payments");
		
	}

	@Override
	public void cardPayments() {
		System.out.println("card payments");
		
	}

	@Override
	public void internetBanking() {
		System.out.println("Internet Banking");
		
	}
	
	public void recordPaymentDetails() {
		System.out.println("Payment details Recorded");
	}

}

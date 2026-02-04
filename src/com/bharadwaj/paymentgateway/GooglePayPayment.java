package com.bharadwaj.paymentgateway;

public class GooglePayPayment implements PaymentGateway {

	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " using Google Pay");
		
	}
	
	

}

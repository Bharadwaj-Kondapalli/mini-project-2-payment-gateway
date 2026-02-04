package com.bharadwaj.paymentgateway;

public class PhonePePayment implements PaymentGateway {
	
	@Override
	public void pay(double amount) {
		System.out.println("Paid " +amount+ " Using PhonePe");
	}

}

package com.bharadwaj.paymentgateway;

public class PaytmPayment implements PaymentGateway{
	
	@Override
	public void pay(double amount) {
		System.out.println("Paid " + amount + " using Paytm");
	}

}

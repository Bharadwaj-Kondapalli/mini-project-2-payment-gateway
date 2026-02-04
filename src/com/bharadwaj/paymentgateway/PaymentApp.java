package com.bharadwaj.paymentgateway;

import java.util.Scanner;

public class PaymentApp {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Choose Payment Method: ");
		System.out.println("1. Paytm");
		System.out.println("2. Google Pay");
		System.out.println("3. PhonePe");
		
		int choice = sc.nextInt();
		
		System.out.println("Enter amount: ");
		double amount = sc.nextDouble();
		
		if(amount <= 0) {
			System.out.println("Invalid amount");
			sc.close();
			return;
		}
		
		PaymentGateway payment = getPaymentGateway(choice);
		
		if(payment == null) {
			System.out.println("Invalid Payment Choice");
			sc.close();
			return;
		}
		
		payment.pay(amount);
		sc.close();
		
		
		
		}
		
		private static PaymentGateway getPaymentGateway(int choice) {
			switch(choice) {
			
			case 1: 
				return new PaytmPayment();
				
			case 2: 
				return new GooglePayPayment();
				
			case 3: 
				return new PhonePePayment();
				
			default:
				return null;
		}
		

	}
	

}

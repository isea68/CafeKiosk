package service;


public class PayService {
	Payment payment;
	
	public PayService(Payment payment){
		this.payment=payment;
	}
	public void processPay(int np) {
	
		payment.pay(np);
	}
	
}
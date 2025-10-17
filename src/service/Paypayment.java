package service;

public class Paypayment implements Payment{

	@Override
	public void pay(int np) {
		System.out.println("페이 결제가 완료되었습니다.");
	}
}

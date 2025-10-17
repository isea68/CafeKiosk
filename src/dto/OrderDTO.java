package dto;

import java.sql.Date;

public class OrderDTO {
	int orderNum = 0;
	String telNo = null;
	String menu = null;
	int qty = 0;
	int price = 0;
	int totalPrice = 0;
	Date indate;
	
	public OrderDTO() {
		// TODO Auto-generated constructor stub
	}
	
	public int getNum() {
		return orderNum;
	}
	public void setNum(int orderNum) {
		this.orderNum = orderNum;
	}
	public String getTelNo() {
		return telNo;
	}
	public void setTelNo(String telNo) {
		this.telNo = telNo;
	}
	public String getMenu() {
		return menu;
	}
	public void setMenu(String menu) {
		this.menu = menu;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Date getIndate() {
		return indate;
	}
	public void setIndate(Date indate) {
		this.indate = indate;
	}
	
	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}

	@Override
	public String toString() {
		return "menuDTO [num=" + orderNum + ", telNo=" + telNo + ", menu=" + menu + ", qty=" + qty + ", price=" + price
				+ ", indate=" + indate + "]";
	}
}

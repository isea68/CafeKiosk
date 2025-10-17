package service;

import java.util.ArrayList;

import dao.MenuDAO;
import dto.MenuDTO;
import dto.OrderDTO;

public class GuestService {
	private static GuestService guestservice = null;
	private ArrayList<OrderDTO> orderList = new ArrayList<>();
	
	//싱글톤 적용
	public static GuestService getInstance() {
		if(guestservice == null) {
			guestservice = new GuestService();
		}
		return guestservice;
	}
	
	//MenuGui에서 콜 받고 menu list를 MenuGui에 다시 보내주는 메서드
	public ArrayList<MenuDTO> menuList() {
		MenuDAO menudao = new MenuDAO();
		ArrayList<MenuDTO> list = menudao.selectAll();
		return list;
	}
	
	//결제 전 임시 주문 추가(DB 저장 아님)
	public void addOrder(OrderDTO orderdto) {
		orderList.add(orderdto);
	}
	
	//임시 주문 전체 반환
	public ArrayList<OrderDTO> getOrderList(){
		return orderList;
	}
	
	//임시 주문 초기화
	public void clearOrder() {
		orderList.clear();
	}

}

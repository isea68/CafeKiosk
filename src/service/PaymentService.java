package service;

import java.util.ArrayList;

import dao.GuestDAO;
import dao.OrderDAO;
import dto.GuestDTO;
import dto.OrderDTO;

public class PaymentService {

    private final GuestDAO gtdao = new GuestDAO();
    private final OrderDAO orderdao = new OrderDAO();
    private ArrayList<OrderDTO> list = new ArrayList<>();
    private int orderNum = orderdao.getMaxOrderNum() + 1;
    private int returnOrderNum = 0;
    
    public void saveOrderList(ArrayList<OrderDTO> orderList) {
    	for(OrderDTO order : orderList) {
    		order.setNum(orderNum);
    		returnOrderNum = orderNum;
    		orderdao.insert(order);
    	}
    	orderNum++;
    	
    	list = orderList;
    }
    
    public ArrayList<OrderDTO> returnList(){
    	ArrayList<OrderDTO> returnList = orderdao.selectByOrderNum(returnOrderNum);

    	return returnList;
    }
    
    public int returnOrderNum() {
    	return orderNum -1;
    }
    
    public boolean registerGuest(String telNo) {
        if (telNo != null && telNo.length() == 13) {
            GuestDTO dto = new GuestDTO();
            dto.setTelNo(telNo);
            gtdao.insert(dto);
            return true; // 등록 성공
        } else {
            return false; // 등록 실패 (13자리가 아님)
        }
    }

    public boolean isRegistered(String telNo) {
        return gtdao.selectOne(telNo) != null;
    }
    

    public int getGuestPoints(String telNo) {
        GuestDTO dto = gtdao.selectOne(telNo);
        if (dto != null) {
            return dto.getPoint();
        }
        return 0;
    }

    public void updateGuestPoints(String telNo, int newPoints) {
        GuestDTO dto = new GuestDTO();
        dto.setTelNo(telNo);
        dto.setPoint(newPoints);
        gtdao.update(dto);
    }

    public int calculateFinalPrice(int totalPrice, int usedPoints) {
        return totalPrice - usedPoints;
    }

    public int calculateEarnedPoints(int finalAmount) {
        return (int) (finalAmount * 0.05);
    }

    public void processPayment(int finalAmount, Payment paymentMethod) {
        PayService payService = new PayService(paymentMethod);
        payService.processPay(finalAmount);
    }
    
    
}
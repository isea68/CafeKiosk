package gui.guest;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import dao.GuestDAO;
import dao.OrderDAO;
import dto.GuestDTO;
import dto.OrderDTO;
import gui.MainGui;
import service.Payment;
import service.PaymentService;

public class ReceiptGui extends JFrame implements ActionListener{
	
    private JTextField phoneField, totalPrice, totalUsedPoint, finalPrice;
  	private JPanel orderPanel, totalPanel;
    private JLabel pointInfoLabel;
    private JButton menuButton;
    private JLabel orderNumberLabel;
    private JScrollPane orderScrollPane;
    private DefaultTableModel tableModel;
    private JTable orderTable;
    
    GuestDAO gtdao = new GuestDAO();
    OrderDAO orderdao = new OrderDAO();
    PaymentService paymentservice;
    
    
    public ReceiptGui(String phone, int usedPoints, int earnedPoints, int totalAmount, int finalAmount,
            Payment paymentMethod, PaymentService paymentservice) {
    	
    	this.paymentservice = paymentservice;
    	
        setTitle("영수증");
        setSize(400, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.white);

        JLabel phoneLabel = new JLabel("전화번호:");
        phoneLabel.setBounds(20, 20, 80, 30);
        add(phoneLabel);

        phoneField = new JTextField(phone.equals("비회원") ? "비회원" : maskPhone(phone));
        phoneField.setBounds(100, 20, 150, 30);
        phoneField.setEditable(false);
        add(phoneField);

        pointInfoLabel = new JLabel();
        pointInfoLabel.setBounds(20, 60, 350, 30);
        add(pointInfoLabel);

        orderNumberLabel = new JLabel();
        orderNumberLabel.setBounds(20, 78, 350, 30);
        add(orderNumberLabel);
        
        
        int orderNum = paymentservice.returnOrderNum();
        orderNumberLabel.setText("주문번호: " + orderNum);
        
        // 1. tableModel & orderTable 생성
      	String[] columnNames = {"메뉴", "수량", "가격"};
      	tableModel = new DefaultTableModel(columnNames, 0);
   		orderTable = new JTable(tableModel);
   		
        // 2. JScrollPane 생성 후 JTable 포함
        orderScrollPane = new JScrollPane(orderTable);
        
        // 3. orderPanel에 추가
        orderPanel = new JPanel(new BorderLayout());
        orderPanel.setBounds(20, 100, 340, 300);
        orderPanel.setBorder(BorderFactory.createTitledBorder("주문 내역"));
        orderPanel.add(orderScrollPane, BorderLayout.CENTER);
       
        
        menuButton = new JButton("메뉴화면");
        menuButton.setBounds(140, 420, 100, 40);
        add(menuButton);

        menuButton.addActionListener(this);

        loadOrder(phone, usedPoints, earnedPoints, totalAmount, finalAmount);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        dispose();
        new MenuGui();
    }


    private void loadOrder(String phone, int usedPoints, int earnedPoints, int totalAmount, int finalAmount) {
        if (!phone.equals("비회원")) {
            GuestDTO guest = gtdao.selectOne(phone);
            if (guest != null) {
            	int previousPoints = guest.getPoint();
                int remainingPoints = previousPoints - usedPoints + earnedPoints;
                
                pointInfoLabel.setText("사용: " + usedPoints + "P / 적립: " + earnedPoints + "P / 잔여: " + remainingPoints + "P");

                GuestDTO updatedGuest = new GuestDTO();
                updatedGuest.setTelNo(phone);
                updatedGuest.setPoint(remainingPoints);
                gtdao.update(updatedGuest);
            } else {
                
                pointInfoLabel.setText("회원 정보가 없습니다.");
            }
        } else {
            pointInfoLabel.setText("사용: 0P / 적립: 0P / 잔여: 0P");
        }
        
        // JTable 초기화
        tableModel.setRowCount(0); // 기존 데이터 제거
        
        ArrayList<OrderDTO> orderList = paymentservice.returnList();
        int total = 0;
        // 주문 내역 JTable에 추가
        for(OrderDTO order : orderList) {
        	String menu = order.getMenu();
        	int price = order.getPrice();
        	int qty = order.getQty();
        	
        	Object[] row = {menu, qty, price};
        	tableModel.addRow(row);
        	total = order.getTotalPrice();
        }
        
        // 마지막 행에 총 금액 표시
        totalPanel = new JPanel();
        totalPanel.setLayout(new GridLayout(3,1,0,5));
        
        totalPrice = new JTextField("총 금액:" + total + "원");
        totalPrice.setEditable(false); // 편집 불가
        totalUsedPoint = new JTextField("사용한 포인트:" + usedPoints + "P");
        totalUsedPoint.setEditable(false);
        finalPrice = new JTextField("결제 금액: " + finalAmount + "원");
        finalPrice.setEditable(false);
        
        // JPanel에 추가
        totalPanel.add(totalPrice);
        totalPanel.add(totalUsedPoint);
        totalPanel.add(finalPrice);
        
	    orderPanel.add(totalPanel, BorderLayout.SOUTH);
	  
	    // 마지막에 orderPanel 셋팅
	    add(orderPanel);
        
    }

    public static String maskPhone(String telNo) {
        if (telNo != null && telNo.length() == 11) {
            return telNo.substring(0, 3) + "****" + telNo.substring(7);
        } else {
            return telNo;
        }
    }
}


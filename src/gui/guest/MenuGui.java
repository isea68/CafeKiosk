package gui.guest;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import dto.MenuDTO;
import dto.OrderDTO;
import gui.MainGui;
import service.GuestService;

public class MenuGui extends JFrame implements ActionListener {
	private GuestService guest = GuestService.getInstance();
	private ArrayList<MenuDTO> list = guest.menuList();
	private JButton[] button, minus, plus;
	private JTextField[] quantity;
	private ImageIcon[] icon;
	private JButton backButton, closeButton, payButton;
	
	private JLabel totalPrice;
	private JPanel northPanel, centerPanel, orderPanel, pricePanel, southPanel;
	private JPanel[] menuPanel, howManyPanel;
	private JScrollPane menuScrollPane, orderScrollPane;
	private DefaultTableModel tableModel;
	private JTable orderTable;
	private Dimension frameSize, screenSize;

	private int[] count = new int[list.size()];
	private int total, amount;
	
	public MenuGui() {
		super.setSize(400, 600); // 가로, 세로
		setLocationRelativeTo(null); // 화면중앙에 위치하기
		this.setTitle("카페키오스크 - 메뉴 화면");

		//screenSizeLocation(); // 모니터 중앙에 프레임 띄우기

		menuButton();
		orderList();
		backAndcloseButton();

		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	public void menuButton() {
		northPanel = new JPanel();
		northPanel.setLayout(new GridLayout(0, 3, 3, 3)); //세로로 자동 증가
		
		//스크롤 작업
		JScrollPane menuScrollPane = new JScrollPane(northPanel);
		menuScrollPane.setPreferredSize(new Dimension(400, 300)); //높이 조정 가능
		
		this.add(menuScrollPane, BorderLayout.NORTH);
		
		//배열 초기화
		menuPanel = new JPanel[list.size()];
		howManyPanel = new JPanel[list.size()];
		button = new JButton[list.size()];
		minus = new JButton[list.size()];
		plus = new JButton[list.size()];
		quantity = new JTextField[list.size()];
		icon = new ImageIcon[list.size()];
		
		//버튼 설정
		for(int i=0; i<list.size(); i++) {
			menuPanel[i] = new JPanel(new BorderLayout());
						
			howManyPanel[i] = new JPanel();
			
			//메뉴 버튼(+이미지)
			button[i] = new JButton();
			button[i].setText("<HTML><center>"+list.get(i).getName()
								+"<br>"+list.get(i).getPrice()+"원</HTML>");
			button[i].setForeground(Color.DARK_GRAY);
			button[i].setPreferredSize(new Dimension(90, 90));
			// 텍스트 위치를 아이콘 위로
			button[i].setHorizontalTextPosition(SwingConstants.CENTER);
			
			String menuName = list.get(i).getName(); //메뉴명
			String fileName = menuName +".png"; //파일명
			
			//이미지 로드&null체크
			URL imgURL = getClass().getResource("/" + fileName);
			if(imgURL != null) {
				icon[i] = new ImageIcon(imgURL);
				icon[i] = imageSetSize(icon[i], 90, 90);
				
				//메뉴명과 파일명이 일치하면 버튼에 아이콘 추가
				if(fileName.equals(menuName+".png")) {
					button[i].setIcon(icon[i]);
				}
			}else {
				// 메뉴에 해당하는 이미지가 없을 경우 기본 이미지 로드
				URL defaultURL = getClass().getResource("/default.png");
				if(defaultURL != null) {
					icon[i] = new ImageIcon(defaultURL);
					icon[i] = imageSetSize(icon[i], 90, 90);
					button[i].setIcon(icon[i]);
				}
			}
					
			//숫자 버튼
			quantity[i] = new JTextField("0",2); //글자 2자리까지 보임
			quantity[i].setBackground(Color.white);
			quantity[i].setEditable(false);
						
			//"-"버튼
			minus[i] = new JButton("-");
			minus[i].setEnabled(false);
			
			//"+"버튼
			plus[i] = new JButton("+");
			plus[i].setEnabled(false);
				
			menuPanel[i].add(button[i], BorderLayout.NORTH);
			howManyPanel[i].add(minus[i]);
			howManyPanel[i].add(quantity[i]);
			howManyPanel[i].add(plus[i]);
			menuPanel[i].add(howManyPanel[i], BorderLayout.SOUTH);
			
			northPanel.add(menuPanel[i]);
			
			//이벤트 등록
			button[i].addActionListener(this);
			minus[i].addActionListener(this);
			plus[i].addActionListener(this);
		}
	}
	
	ImageIcon imageSetSize(ImageIcon icon, int i, int j) { //image Size 셋팅
		Image ximg = icon.getImage(); //ImageIcon을 image로 변환
		Image yimg = ximg.getScaledInstance(i, j, java.awt.Image.SCALE_SMOOTH);
		ImageIcon xyimg = new ImageIcon(yimg);
		return xyimg;
	}

	public void orderList() {
		//주문내역 & 총 금액 패널 (Center Panel)
		centerPanel = new JPanel(new BorderLayout());
		orderPanel = new JPanel(new BorderLayout());
		pricePanel = new JPanel(new BorderLayout());
		super.add(centerPanel, BorderLayout.CENTER);
		
		//주문내역 테이블(West)
		String[] columnNames = {"메뉴", "수량", "가격"};
		tableModel = new DefaultTableModel(columnNames, 0);
		orderTable = new JTable(tableModel);
		orderScrollPane = new JScrollPane(orderTable);
		orderPanel.add(orderScrollPane, BorderLayout.CENTER);
		centerPanel.add(orderPanel, BorderLayout.CENTER);
		
		//총 금액 패널(East)	
		pricePanel.setLayout(new GridLayout(2,1,10,10)); //세로로 정렬
		pricePanel.setPreferredSize(new Dimension(150,100)); //너비 조정
		pricePanel.setBackground(Color.GREEN);
		
		totalPrice = new JLabel("총 금액: 0원");
		payButton = new JButton("결제");

		pricePanel.add(totalPrice);
		pricePanel.add(payButton);
		
		centerPanel.add(pricePanel,BorderLayout.EAST);
		
		payButton.addActionListener(this);
		
	}
	
	public void updateOrderTable() {
		tableModel.setRowCount(0);
		total = 0;
		for(int i=0; i<list.size(); i++) {
			if(count[i] > 0) {
				amount = count[i]*list.get(i).getPrice();
				total += amount;
				Object[] row = {list.get(i).getName(), count[i], amount};
				tableModel.addRow(row);
			}
		}
		
		totalPrice.setText("총 금액:"+total+"원");
	}
	
	public void resetOrder() {
		//영수증창 돌아가기 버튼 누르면 메뉴 초기화
		for(int i=0; i<list.size(); i++) {
			count[i] = 0;
			quantity[i].setText("0");
			button[i].setEnabled(true);
			minus[i].setEnabled(false);
			plus[i].setEnabled(false);
		}
		
		updateOrderTable();
	}
	
	//돌아가기&종료 버튼
	public void backAndcloseButton() {
		southPanel = new JPanel(new FlowLayout());
		this.add(southPanel,"South");
		backButton = new JButton("돌아가기");
		closeButton = new JButton("종료");
		southPanel.add(backButton);
		southPanel.add(closeButton);
		
		backButton.addActionListener(this);
		closeButton.addActionListener(this);
	}
	
	//1. 결제버튼 누르면 List를 PaymentGui로 전달 2. 결제창 콜
	private void payButtonEvent() {
		for(int i=0; i<list.size(); i++) {
			if(count[i]>0) {
				//PaymentGui로 보낼 객체
				String name = list.get(i).getName();
				int price = list.get(i).getPrice();
				int qty = count[i];
				
				OrderDTO orderdto  = new OrderDTO();
				orderdto.setMenu(name);
				orderdto.setPrice(price);
				orderdto.setQty(qty);
				orderdto.setTotalPrice(total);
				
				guest.addOrder(orderdto); // 임시저장(DB저장 아님)
			}
		}
		setVisible(false);
		PaymentGui paymentGui = new PaymentGui(this);
		paymentGui.totalAndnowPrice(total);
		paymentGui.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		for (int i = 0; i < list.size(); i++) {
			//버튼 이벤트
			if (e.getSource() == button[i]) {
				count[i] = 1; //기본 수량 1로 시작
				quantity[i].setText(count[i]+"");
				
				minus[i].setEnabled(true);
				plus[i].setEnabled(true);
				button[i].setEnabled(false);
				
				updateOrderTable();  //주문내역 갱신
			}
			
			//[-]버튼 이벤트
			if(e.getSource() == minus[i]) {
				if(count[i] > 0) {
					count[i]--;
					quantity[i].setText(count[i]+"");
					if(count[i] == 0) {
						minus[i].setEnabled(false);
						plus[i].setEnabled(false);
						button[i].setEnabled(true);
					}
					
					updateOrderTable(); //주문내역 갱신
				}
			}
			
			//[+]버튼 이벤트
			if(e.getSource() == plus[i]) {
				count[i]++;
				quantity[i].setText(count[i]+"");
				if(count[i] > 0) {
					minus[i].setEnabled(true);
				}
				
				updateOrderTable(); //주문내역 갱신
			}
		}
			
		//결제버튼 이벤트
		if(e.getSource() == payButton) {
			if(tableModel.getRowCount() == 0) {
				JOptionPane.showMessageDialog(this, "주문내역이 없습니다");
			}else {
				//JOptionPane.showMessageDialog(this, "총 결제금액"+totalPrice.getText());
				payButtonEvent();
			}
				
		}
		
		//돌아가기 버튼 이벤트
		if(e.getSource() == backButton) {
			setVisible(false);
			MainGui maingui = new MainGui();
			maingui.setVisible(true);
		}
		
		//종료 버튼 이벤트
		if(e.getSource() == closeButton) {
			System.exit(0);
		}
	}
}
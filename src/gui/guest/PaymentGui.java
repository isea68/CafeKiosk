package gui.guest;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dto.OrderDTO;
import service.Cardpayment;
import service.GuestService;
import service.PaymentService;
import service.Paypayment;

public class PaymentGui extends JFrame implements ActionListener {
	OrderDTO orderdto = new OrderDTO();
	
	private JButton initbtn = new JButton("등록");
	private JButton searchbtn = new JButton("조회");
	private JCheckBox ckbox = new JCheckBox();
	private JButton etc = new JButton("더보기");
	private JButton usebtn = new JButton("사용");
	private JButton cardbtn = new JButton("카드");
	private JButton paybtn = new JButton("페이");
	private JButton backbtn = new JButton("돌아가기");
	
	private JLabel totalprice = new JLabel();
	private JLabel nowprice = new JLabel();

	private JLabel phoneLabel = new JLabel("전화번호: ");
	private JLabel agree = new JLabel("개인정보제공동의");
	private JLabel pointLabel = new JLabel("포인트: ");
	private JLabel ptLabel = new JLabel();
	private JTextField pointtext = new JTextField();
	private JLabel point = new JLabel("Point");
	private JLabel total = new JLabel("총금액: ");
	private JLabel now = new JLabel("결제금액: ");
	private JTextField phtext = new JTextField();
	private ImageIcon icon = new ImageIcon();
	private int totalPrice = 0;
	
	private MenuGui menuGui;
	private service.Payment paymentMethod;
	private PaymentService paymentService = new PaymentService();

	public PaymentGui(MenuGui menuGui) {
		this.menuGui = menuGui;
		initialvalue();
		addcomponent();
		add(totalprice);
		add(backbtn);
		deco();
		addaction();
	}

	private void addaction() {
		initbtn.addActionListener(this);
		searchbtn.addActionListener(this);
		etc.addActionListener(this);
		cardbtn.addActionListener(this);
		paybtn.addActionListener(this);
		backbtn.addActionListener(this);
		usebtn.addActionListener(this);
		ckbox.addActionListener(this);
	}
	
	public void totalAndnowPrice(int totalAmount) {
		this.totalPrice = totalAmount;
		totalprice.setText(totalPrice+"원");
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String telNo = phtext.getText().trim();
		String pointInput = pointtext.getText().trim();
		int totalAmount = totalPrice;

		if (e.getSource() == initbtn) {
			if (!ckbox.isSelected()) {
				JOptionPane.showMessageDialog(this, "개인정보제공동의를 확인해주세요.", "알림", JOptionPane.INFORMATION_MESSAGE);
			} else {
				if (!paymentService.isRegistered(telNo)) {
				    if (paymentService.registerGuest(telNo)) {
				        JOptionPane.showMessageDialog(this, "신규회원을 등록합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				    } else {
				        JOptionPane.showMessageDialog(this, "전화번호는 13자리여야 합니다.(-포함)", "오류", JOptionPane.ERROR_MESSAGE);
				    }
				} else {
				    JOptionPane.showMessageDialog(this, "이미 등록된 회원입니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				}
			}

		} else if (e.getSource() == searchbtn) {
			if (paymentService.isRegistered(telNo)) {
				int points = paymentService.getGuestPoints(telNo);
				ptLabel.setText(points + " point");
			} else {
				ptLabel.setText("회원 정보 없음");
				JOptionPane.showMessageDialog(this, "해당 전화번호의 회원 정보가 없습니다.", "알림", JOptionPane.WARNING_MESSAGE);
			}

		} else if (e.getSource() == etc) {
			JOptionPane.showMessageDialog(this, "본인의 핸드폰번호를 귀사에 제공하는 것에 동의합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);

		} else if (e.getSource() == usebtn) {
			try {
				int usedPoints = Integer.parseInt(pointInput);
				int availablePoints = paymentService.getGuestPoints(telNo);
				
				if(availablePoints < 5000) {
					JOptionPane.showMessageDialog(this, "포인트는 5000점 이상일 때만 사용 가능합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				}else if (usedPoints > availablePoints) {
					JOptionPane.showMessageDialog(this, "포인트가 부족합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				} else {
					int finalPrice = paymentService.calculateFinalPrice(totalAmount, usedPoints);
					nowprice.setText(String.valueOf(finalPrice+"원"));
				}
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "숫자를 입력하세요", "알림", JOptionPane.INFORMATION_MESSAGE);
			}

		} else if (e.getSource() == cardbtn || e.getSource() == paybtn) {
			
			if (e.getSource() == cardbtn) {
				JOptionPane.showMessageDialog(this, "카드 결제를 진행합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				paymentMethod = new Cardpayment();
			} else {
				JOptionPane.showMessageDialog(this, "페이 결제를 진행합니다.", "알림", JOptionPane.INFORMATION_MESSAGE);
				paymentMethod = new Paypayment();
			}

			String phone = telNo.isEmpty() ? "비회원" : telNo;
			int usedPoints = 0;

			try {
				usedPoints = Integer.parseInt(pointInput);
			} catch (NumberFormatException ignored) {
			}

			int finalPrice = paymentService.calculateFinalPrice(totalAmount, usedPoints);
			int earnedPoints = paymentService.calculateEarnedPoints(finalPrice);

			paymentService.processPayment(finalPrice, paymentMethod);
			
			// PaymentService에 보내야할 리스트
			GuestService guestservice = GuestService.getInstance();
			ArrayList<OrderDTO> orderList = guestservice.getOrderList();
			paymentService.saveOrderList(orderList);
			guestservice.clearOrder(); // 저장 후 장바구니 비우기

			new ReceiptGui(phone, usedPoints, earnedPoints, totalAmount, finalPrice, paymentMethod, paymentService);
			setVisible(false);

		} else if (e.getSource() == backbtn) {
			//주문 목록 초기화
			GuestService.getInstance().clearOrder();
			
			setVisible(false);
			menuGui.setVisible(true);
			
		}
	}

	public void deco() {
		getContentPane().setBackground(Color.orange);

		
		String imagePath = "/결제화면.png"; //파일명
		URL url = getClass().getResource(imagePath);
		ImageIcon backgroundIcon = new ImageIcon(url);
		
		Image img = backgroundIcon.getImage().getScaledInstance(400, 450, Image.SCALE_SMOOTH);
		backgroundIcon = new ImageIcon(img);

		
		JLabel backgroundLabel = new JLabel(backgroundIcon);
		backgroundLabel.setBounds(0, 0, 400, 450); // 프레임 크기와 일치

		
		getLayeredPane().add(backgroundLabel, new Integer(Integer.MIN_VALUE));

		
		((JPanel) getContentPane()).setOpaque(false);
		
		getContentPane().setBackground(Color.orange);
		JLabel[] labels = { phoneLabel, agree, pointLabel, ptLabel, point, total, now, totalprice, nowprice };
		for (JLabel label : labels)
			label.setForeground(Color.black);

		initbtn.setBackground(Color.red);
		initbtn.setForeground(Color.white);
		searchbtn.setBackground(Color.blue);
		searchbtn.setForeground(Color.WHITE);
	}

	public void addcomponent() {
		initbtn.setBounds(320, 5, 60, 30);
		add(initbtn);
		searchbtn.setBounds(320, 40, 60, 30);
		add(searchbtn);
		phoneLabel.setBounds(10, 10, 100, 50);
		add(phoneLabel);
		phtext.setBounds(80, 20, 150, 40);
		add(phtext);
		ckbox.setBounds(80, 60, 20, 20);
		add(ckbox);
		agree.setBounds(110, 45, 120, 50);
		add(agree);
		etc.setBounds(220, 60, 80, 20);
		add(etc);
		pointLabel.setBounds(10, 90, 100, 50);
		add(pointLabel);
		ptLabel.setBounds(80, 90, 150, 50);
		add(ptLabel);
		pointtext.setBounds(80, 130, 100, 30);
		add(pointtext);
		point.setBounds(180, 120, 150, 50);
		add(point);
		usebtn.setBounds(215, 130, 60, 30);
		add(usebtn);
		total.setBounds(10, 180, 60, 50);
		add(total);
		now.setBounds(10, 240, 60, 50);
		add(now);
		totalprice.setBounds(80, 180, 100, 50);
		add(totalprice);
		nowprice.setBounds(80, 240, 100, 50);
		add(nowprice);
		cardbtn.setBounds(50, 320, 60, 50);
		add(cardbtn);
		paybtn.setBounds(150, 320, 60, 50);
		add(paybtn);
		backbtn.setBounds(250, 320, 90, 50);
		add(backbtn);
	}

	public void initialvalue() {
		setTitle("키오스크-결제화면");
		setSize(400, 450);
		setLayout(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
	}

}

package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import gui.admin.LoginGui;
import gui.guest.MenuGui;


public class MainGui extends JFrame implements ActionListener{
	private JButton guestbtn = new JButton("손님");
	private JButton adminbtn = new JButton("관리자");
	private JButton escbtn = new JButton("종료");
	private JLabel imageLabel;
	
	public MainGui() {
		setTitle("카페 키오스크 - 시작 화면");
		setSize(400, 600);

		//배경화면 이미지1
		ImageIcon icon = new ImageIcon(getClass().getResource("/start.gif"));
		imageLabel = new JLabel(icon);
		imageLabel.setBounds(0, 0, 400, 600);
		setContentPane(imageLabel); // 배경으로 설정
		imageLabel.setLayout(null); // 배경 위에 컴포넌트 올릴 수 있도록 설정
		
		setLocationRelativeTo(null);
		
		guestbtn.setBounds(70, 150, 120, 80);
		imageLabel.add(guestbtn);
		
		adminbtn.setBounds(200, 150, 120, 80);
		imageLabel.add(adminbtn);
		
		escbtn.setBounds(160, 400, 80, 40);
		imageLabel.add(escbtn);
		
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		addaction();
	}

	public void addaction() {
		guestbtn.addActionListener(this);
		adminbtn.addActionListener(this);
		escbtn.addActionListener(this);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==guestbtn) {
			this.setVisible(false);
			new MenuGui();
		}else if(e.getSource()==adminbtn) {
			this.setVisible(false);
			new LoginGui(this);
		}else if(e.getSource()==escbtn) {
			System.exit(0);
		}
		
	}

}

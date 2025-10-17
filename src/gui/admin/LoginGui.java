package gui.admin;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import service.AdminService;


public class LoginGui extends JFrame implements ActionListener{
	JFrame mainGUI;
	private AdminService adminservice = AdminService.getInstance();
	private JCheckBox pwck = new JCheckBox();
	private JPasswordField pwt = new JPasswordField();
	private JButton backbtn = new JButton("돌아가기");
	private JButton loginbtn = new JButton("로그인");
	String loginid = null;
	String loginpw = null;
	
	public LoginGui(JFrame jFrame) {
		mainGUI = jFrame;
		
		setTitle("카페 키오스크 - 관리자 로그인 화면");
		setSize(400, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		JLabel id = new JLabel("ID");
		id.setBounds(100, 90, 100, 100);
		add(id);
		JLabel pw = new JLabel("PW");
		pw.setBounds(100, 190, 100, 100);
		add(pw);
		JTextField idt=new JTextField();
		idt.setBounds(100, 150, 100, 40);
		add(idt);
		
		//체크박스 & 비밀번호 필드 셋팅
		pwt.setBounds(100, 250, 100, 40);
		add(pwt);

		pwck.setBounds(200, 250, 20, 20);
		add(pwck);
		JLabel ck = new JLabel("비밀번호 확인하기");
		ck.setBounds(220, 230, 120, 60);
		add(ck);
		
		loginbtn.setBounds(90, 400, 90, 50);
		add(loginbtn);
		
		backbtn.setBounds(200, 400, 90, 50);
		add(backbtn);
		setVisible(true);
		addaction();
		
		idt.addKeyListener(new KeyListener() {

			@Override
			public void keyPressed(KeyEvent arg0) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void keyReleased(KeyEvent arg0) {
				loginid = idt.getText();
				
			}

			@Override
			public void keyTyped(KeyEvent arg0) {
				// TODO Auto-generated method stub
				
			}
			
		});
		
		pwt.addKeyListener(new KeyListener() {

			@Override
			public void keyPressed(KeyEvent arg0) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void keyReleased(KeyEvent arg0) {
				loginpw = pwt.getText();
				
			}

			@Override
			public void keyTyped(KeyEvent arg0) {
				// TODO Auto-generated method stub
				
			}
			
		});
	}


	public void addaction() {
		loginbtn.addActionListener(this);
		backbtn.addActionListener(this);
		pwck.addActionListener(this);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==backbtn) {
			setVisible(false);
			mainGUI.setVisible(true);
		}else if (e.getSource()==loginbtn) {
			String adminId = adminservice.getLoginId();
			String adminPw = adminservice.getLoginPw();
			if(loginid.equals(adminId) && loginpw.equals(adminPw)) {
				setVisible(false);
				new AdminGui(mainGUI);
			}
		}else if (pwck.isSelected()) {
			pwt.setEchoChar((char) 0);
		} else if(!pwck.isSelected()){
			pwt.setEchoChar('*');
		}
		
	}

}
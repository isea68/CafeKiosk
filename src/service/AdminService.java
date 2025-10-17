package service;

public class AdminService {
	private String loginId = "1111";
	private String loginPw = "1111";
	private static AdminService adminservice = null;
	
	public static AdminService getInstance() {
		if(adminservice == null) {
			adminservice = new AdminService();
		}
		return adminservice;
	}
	
	public String getLoginId() {
		return loginId;
	}
	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}
	public String getLoginPw() {
		return loginPw;
	}
	public void setLoginPw(String loginPw) {
		this.loginPw = loginPw;
	}
	

	
}
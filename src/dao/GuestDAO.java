package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import dto.GuestDTO;

public class GuestDAO {
	private String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	private String user = "system";
	private String password = "1111";
	private Connection conn = null;

	public void insert(GuestDTO gtdto) {
		getConnection();
		if (conn != null) {
			String sql = "insert into guest values (?,?)";
			PreparedStatement psmt = null;
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, gtdto.getTelNo());
				psmt.setInt(2, gtdto.getPoint());
				int r = 0;
				r = psmt.executeUpdate();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} finally {
				try {
					conn.close();
					psmt.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		}

	}
	
	public ArrayList<GuestDTO> selectAll() {
		
		ArrayList<GuestDTO> list=new ArrayList<>();
		if(getConnection()!=null) {
			String sql="select * from guest";
			
			Statement stmt = null;
			ResultSet rs = null;
			try {
				stmt=conn.createStatement();
				rs=stmt.executeQuery(sql);
				
				while(rs.next()) {
					String telNo = rs.getString(1);
					int point = rs.getInt(2);
					
					GuestDTO gtdto = new GuestDTO();
					gtdto.setTelNo(telNo);
					gtdto.setPoint(point);
					list.add(gtdto);
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			finally {
				try {
					stmt.close();
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		return list;
	}
	
	public void update(GuestDTO gtdto) {
		if(getConnection()!=null) {
			String sql ="update guest set point=? where tel_no=?";
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setInt(1, gtdto.getPoint());
				psmt.setString(2, gtdto.getTelNo());
				System.out.println(gtdto.getPoint());
				int r = psmt.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			} finally {
				try {
					psmt.close();
					conn.close();
				} catch (SQLException e) {
				}
			}			
		}
	}
	
	public void update(GuestDTO gtdto, String oldTelNo) {
		if(getConnection()!=null) {
			String sql ="update guest set tel_no=?, point=? where tel_no=?";
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, gtdto.getTelNo());
				psmt.setInt(2, gtdto.getPoint());
				psmt.setString(3, oldTelNo);
				
				int r = psmt.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			} finally {
				try {
					psmt.close();
					conn.close();
				} catch (SQLException e) {
				}
			}			
		}
	}
	
	public void delete(String telNo) {
		if(getConnection()!=null) {
			String sql="delete from guest where tel_no=?";		
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, telNo);
				int r = psmt.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			} finally {
				try {
					psmt.close();
					conn.close();
				} catch (SQLException e) {
				}
			}			
		}		
	}
	public GuestDTO selectOne(String telNo) {
		GuestDTO gt =null;
		String sql="select * from guest where tel_no=?";
		PreparedStatement psmt=null;
		ResultSet rs=null;
		if(getConnection()!=null) {
			try {
				psmt=conn.prepareStatement(sql);
				psmt.setString(1, telNo);
				rs = psmt.executeQuery();
				if(rs.next()) {
					gt = new GuestDTO();
					gt.setTelNo(rs.getString("tel_no"));
					gt.setPoint(rs.getInt("point"));
				}
				
			}catch (Exception e) {
			}finally {	
				try {
					psmt.close();
					conn.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}		
		return gt;
	}
	
	

	public GuestDAO() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("오라클 드라이버 로드 성공");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public Connection getConnection() {
		try {
			conn = DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;

	}

}

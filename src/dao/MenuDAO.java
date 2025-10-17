package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import dto.MenuDTO;

public class MenuDAO {
	private String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	private String user = "system";
	private String password = "1111";
	private Connection conn = null;

	public void insert(MenuDTO mndto) {
		getConnection();
		if (conn != null) {
			String sql = "insert into menu values (?,?)";
			PreparedStatement psmt = null;
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, mndto.getName());
				psmt.setInt(2, mndto.getPrice());
				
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
	
	public ArrayList<MenuDTO> selectAll() {
		
		ArrayList<MenuDTO> list=new ArrayList<>();
		if(getConnection()!=null) {
			String sql="select * from menu";
			
			Statement stmt = null;
			ResultSet rs = null;
			try {
				stmt=conn.createStatement();
				rs=stmt.executeQuery(sql);
				
				while(rs.next()) {
					String name = rs.getString(1);
					int price = rs.getInt(2);
					
					MenuDTO mndto = new MenuDTO();
					mndto.setName(name);
					mndto.setPrice(price);
					list.add(mndto);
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
		return list;//占쏙옙占싹곤옙占쏙옙 占쏙옙占쏙옙트占쌍쇽옙 占쏙옙占쏙옙타占쏙옙占쏙옙 ArrayList<WwDTO>
	}
	
	public void update(MenuDTO mndto) {
		if(getConnection()!=null) {
			String sql ="update menu set price=? where name=?";
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setInt(1, mndto.getPrice());
				psmt.setString(2, mndto.getName());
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
	public void update(String originalName, MenuDTO updated) {
		if(getConnection()!=null) {
			String sql ="update menu set name=?, price=? where name=?";
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, updated.getName());
				psmt.setInt(2, updated.getPrice());
				psmt.setString(3, originalName);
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
	public void delete(String name) {
		if(getConnection()!=null) {
			String sql="delete from menu where name=?";		
			PreparedStatement psmt = null;			
			try {
				psmt = conn.prepareStatement(sql);
				psmt.setString(1, name);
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
	public MenuDTO selectOne(String name) {
		MenuDTO mn =null; //占쏙옙체占쏙옙 占쏙옙占쏙옙占쏙옙占쏙옙 占십았댐옙.
		String sql="select * from menu where name=?";
		PreparedStatement psmt=null;
		ResultSet rs=null;
		if(getConnection()!=null) {
			try {
				psmt=conn.prepareStatement(sql);
				psmt.setString(1, name);
				rs = psmt.executeQuery();
				if(rs.next()) {
					mn = new MenuDTO();
					mn.setName(rs.getString("name"));
					mn.setPrice(rs.getInt("price"));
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
		return mn;
	}
	
	

	public MenuDAO() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("�삤�씪�겢 �뱶�씪�씠踰� 濡쒕뱶 �꽦怨�");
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

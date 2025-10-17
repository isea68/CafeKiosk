package dao;

import java.sql.*;
import java.util.ArrayList;
import dto.OrderDTO;

public class OrderDAO {

	// DB 연결 정보
	private String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	private String user = "system";
	private String password = "1111";
	Connection conn = null;
	PreparedStatement psmt = null;
	ResultSet rs = null;

	// 1. INSERT
	public void insert(OrderDTO dto) {
		int result = 0;
		String sql = "INSERT INTO orderMenu(order_num, tel_no, name, qty, price, total_price) "
				+ "VALUES(?, ?, ?, ?, ?, ?)";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			psmt.setInt(1, dto.getNum());
			psmt.setString(2, dto.getTelNo());
			psmt.setString(3, dto.getMenu());
			psmt.setInt(4, dto.getQty());
			psmt.setInt(5, dto.getPrice());
			psmt.setInt(6, dto.getTotalPrice());

			result = psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}
	}

	// 2. SELECT ALL
	public ArrayList<OrderDTO> selectAll() {
		ArrayList<OrderDTO> list = new ArrayList<>();
		String sql = "SELECT * FROM orderMenu ORDER BY order_num";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			rs = psmt.executeQuery();

			while (rs.next()) {
				OrderDTO dto = new OrderDTO();
				dto.setNum(rs.getInt("order_num"));
				dto.setTelNo(rs.getString("tel_no"));
				dto.setMenu(rs.getString("name"));
				dto.setQty(rs.getInt("qty"));
				dto.setPrice(rs.getInt("price"));
				dto.setTotalPrice(rs.getInt("total_price"));
				dto.setIndate(rs.getDate("indate"));

				list.add(dto);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}

		return list;
	}

	// 3. SELECT ONE
	public OrderDTO selectOne(int orderNum) {
		OrderDTO dto = null;
		String sql = "SELECT * FROM orderMenu WHERE order_num = ?";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			psmt.setInt(1, orderNum);
			rs = psmt.executeQuery();

			if (rs.next()) {
				dto = new OrderDTO();
				dto.setNum(rs.getInt("order_num"));
				dto.setTelNo(rs.getString("tel_no"));
				dto.setMenu(rs.getString("name"));
				dto.setQty(rs.getInt("qty"));
				dto.setPrice(rs.getInt("price"));
				dto.setTotalPrice(rs.getInt("total_price"));
				dto.setIndate(rs.getDate("indate"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}

		return dto;
	}

	// 4. UPDATE
	public int update(OrderDTO dto) {
		int result = 0;
		String sql = "UPDATE orderMenu SET tel_no=?, menu=?, qty=?, price=? total_price=? WHERE order_num=?";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			psmt.setString(1, dto.getTelNo());
			psmt.setString(2, dto.getMenu());
			psmt.setInt(3, dto.getQty());
			psmt.setInt(4, dto.getPrice());
			psmt.setInt(5, dto.getTotalPrice());
			psmt.setInt(6, dto.getNum());

			result = psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}

		return result;
	}

	// 5. DELETE
	public int delete(int orderNum) {
		int result = 0;
		String sql = "DELETE FROM orderMenu WHERE order_num=?";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			psmt.setInt(1, orderNum);

			result = psmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}

		return result;
	}
	
	// 6. SELLECT BY ORDERNUM
	public ArrayList<OrderDTO> selectByOrderNum(int orderNum){
		ArrayList<OrderDTO> list = new ArrayList<>();
		String sql = "SELECT * FROM orderMenu WHERE order_num = ?";
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			psmt.setInt(1, orderNum);
			
			rs = psmt.executeQuery();
			
			while (rs.next()) {
				OrderDTO dto = new OrderDTO();
				dto.setNum(rs.getInt("order_num"));
				dto.setTelNo(rs.getString("tel_no"));
				dto.setMenu(rs.getString("name"));
				dto.setQty(rs.getInt("qty"));
				dto.setPrice(rs.getInt("price"));
				dto.setTotalPrice(rs.getInt("total_price"));
				dto.setIndate(rs.getDate("indate"));
				
				list.add(dto);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}

		return list;
	}

	// 🔒 자원 해제 메서드
	private void close() {
		try {
			if (rs != null)
				rs.close();
			if (psmt != null)
				psmt.close();
			if (conn != null)
				conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public int getMaxOrderNum() {
		int maxNum = 0;
		String sql = "SELECT MAX(order_num) FROM orderMenu";
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			conn = DriverManager.getConnection(url, user, password);
			psmt = conn.prepareStatement(sql);
			rs = psmt.executeQuery();

			while (rs.next()) {
				maxNum = rs.getInt(1); // 가장 큰 주문번호
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close();
		}
		return maxNum;
	}
}

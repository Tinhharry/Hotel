package vn.edu.giadinh.persistence;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySQLInvoiceListViewDAO implements InvoiceGateway {
	private Connection conn;

	public MySQLInvoiceListViewDAO() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/hoa_don?useSSL=false&allowPublicKeyRetrieval=true";
		String username = "root";
		String password = "123456";
		conn = DriverManager.getConnection(url, username, password);
	}

	@Override
	public List<InvoiceDTO> getAll() {
		List<InvoiceDTO> list = new ArrayList<>();
		String sql = "SELECT * FROM invoices"; // thay "invoices" bằng tên bảng thật

		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				InvoiceDTO dto = new InvoiceDTO();
				dto.setId(rs.getString("id"));
				dto.setCustomerName(rs.getString("name"));
				dto.setDate(rs.getDate("date")); // java.sql.Date
				dto.setRoomCode(rs.getString("room"));
				dto.setType(rs.getString("type"));
				dto.setUnitPrice(rs.getDouble("total"));
				dto.setQuantity(rs.getInt("hours")); // hoặc days tùy loại invoice

				list.add(dto);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}
}

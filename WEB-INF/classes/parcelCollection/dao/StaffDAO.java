package parcelCollection.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import parcelCollection.connection.ConnectionManager;
import parcelCollection.model.Account;
import parcelCollection.model.Staff;

public class StaffDAO {
	// Required input: (id or account.email)
	public static boolean exist(Staff staff) {
		boolean status = false;
		
		int id = staff.getId();
		Account account = staff.getAccount();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM staff WHERE id=? OR email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, account.getEmail());
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				status = true;
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return status;
	}
	
	// Required input: (id or account.email)
	public static Staff get(Staff staff) {
		int id = staff.getId();
		Account account = staff.getAccount();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM staff WHERE id=? OR email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, account.getEmail());
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				account = new Account();
				account.setEmail(rs.getString("email"));
				
				staff.setId(rs.getInt("id"));
				staff.setName(rs.getString("name"));
				staff.setAccount(AccountDAO.get(account));
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return staff;
	}
	
	// Required input: id, name, account.email
	public static void add(Staff staff) {
		int id = staff.getId();
		String name = staff.getName();
		Account account = staff.getAccount();

		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "INSERT INTO staff(id, name, email) VALUES (?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, account.getEmail());
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: id, name
	public static void update(Staff staff) {
		int id = staff.getId();
		String name = staff.getName();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE staff SET name=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

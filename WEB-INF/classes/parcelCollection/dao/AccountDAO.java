package parcelCollection.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import parcelCollection.connection.ConnectionManager;
import parcelCollection.model.Account;

public class AccountDAO {
	// Required input: email
	public static boolean exist(Account account) {
		boolean status = false;
		
		String email = account.getEmail();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM account WHERE email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);
			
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
	
	// Required input: email, password
	public static boolean validate(Account account) {
		boolean status = false;
		
		String email = account.getEmail();
		String password = account.getPassword();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM account WHERE email=? AND password=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);
			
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
	
	// Required input: email
	public static Account get(Account account) {
		String email = account.getEmail();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM account WHERE email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				account.setEmail(rs.getString("email"));
				account.setPassword(rs.getString("password"));
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return account;
	}
	
	// Required input: email, password
	public static void add(Account account) {
		String email = account.getEmail();
		String password = account.getPassword();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "INSERT INTO account(email, password) VALUES (?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: email, password
	public static void update(Account account) {
		String email = account.getEmail();
		String password = account.getPassword();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE account SET password=? WHERE email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, password);
			ps.setString(2, email);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

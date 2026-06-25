package parcelCollection.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import parcelCollection.connection.ConnectionManager;
import parcelCollection.model.Account;
import parcelCollection.model.Staff;
import parcelCollection.model.Student;

public class StudentDAO {
	// Required input: (id or account.email)
	public static boolean exist(Student student) {
		boolean status = false;
		
		int id = student.getId();
		Account account = student.getAccount();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM student WHERE id=? OR email=?";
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
	
	// Required input: none
	public static ArrayList<Student> getAll() {
		ArrayList<Student> studentList = new ArrayList<Student>();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM student";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Account account = new Account();
				account.setEmail(rs.getString("email"));
				
				Student student = new Student();
				student.setId(rs.getInt("id"));
				student.setName(rs.getString("name"));
				student.setPhoneNumber(rs.getString("phoneNumber"));
				student.setAddress(rs.getString("address"));
				student.setAccount(AccountDAO.get(account));
				
				studentList.add(student);
			}
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return studentList;
	}
	
	// Required input: (id or account.email)
	public static Student get(Student student) {
		int id = student.getId();
		Account account = student.getAccount();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM student WHERE id=? OR email=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, account.getEmail());
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				account = new Account();
				account.setEmail(rs.getString("email"));
				
				student.setId(rs.getInt("id"));
				student.setName(rs.getString("name"));
				student.setPhoneNumber(rs.getString("phoneNumber"));
				student.setAddress(rs.getString("address"));
				student.setAccount(AccountDAO.get(account));
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return student;
	}
	
	// Required input: id, name, phoneNumber, address, account.email
	public static void add(Student student) {
		int id = student.getId();
		String name = student.getName();
		String phoneNumber = student.getPhoneNumber();
		String address = student.getAddress();
		Account account = student.getAccount();

		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "INSERT INTO student(id, name, phoneNumber, address, email) VALUES (?, ?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, phoneNumber);
			ps.setString(4, address);
			ps.setString(5, account.getEmail());
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: id, name, phoneNumber, address
	public static void update(Student student) {
		int id = student.getId();
		String name = student.getName();
		String phoneNumber = student.getPhoneNumber();
		String address = student.getAddress();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE student SET name=?, phoneNumber=?, address=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, phoneNumber);
			ps.setString(3, address);
			ps.setInt(4, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

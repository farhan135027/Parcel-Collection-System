package parcelCollection.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import parcelCollection.connection.ConnectionManager;
import parcelCollection.model.Account;
import parcelCollection.model.Feedback;

public class FeedbackDAO {
	// Required input: id
	public static Feedback get(Feedback feedback) {
		int id = feedback.getId();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM feedback WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				feedback.setId(rs.getInt("id"));
				feedback.setText(rs.getString("text"));
				feedback.setUploadDate(rs.getDate("uploadDate"));
				feedback.setUploadTime(rs.getTime("uploadTime"));
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return feedback;
	}
	
	// Required input: id
	public static Feedback getLast() {
		Feedback feedback = new Feedback();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM feedback";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next() == true) {
				feedback.setId(rs.getInt("id"));
				feedback.setText(rs.getString("text"));
				feedback.setUploadDate(rs.getDate("uploadDate"));
				feedback.setUploadTime(rs.getTime("uploadTime"));
				System.out.println(feedback.getId());
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return feedback;
	}
	
	// Required input: email, password
	public static void add(Feedback feedback) {
		String text = feedback.getText();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "INSERT INTO feedback(text) VALUES (?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, text);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

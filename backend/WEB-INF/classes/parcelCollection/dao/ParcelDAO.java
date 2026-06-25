package parcelCollection.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import parcelCollection.connection.ConnectionManager;
import parcelCollection.model.Account;
import parcelCollection.model.Feedback;
import parcelCollection.model.Parcel;
import parcelCollection.model.Student;

public class ParcelDAO {
	// Required input: id
	public static boolean exist(Parcel parcel) {
		boolean status = false;
		
		String id = parcel.getId();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, id);
			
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
	public static ArrayList<Parcel> getAll() {
		ArrayList<Parcel> parcelList = new ArrayList<Parcel>();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Student student = new Student();
				student.setId(rs.getInt("studentId"));
				student.setAccount(new Account());
				
				Feedback feedback = new Feedback();
				feedback.setId(rs.getInt("feedbackId"));
				
				Parcel parcel = new Parcel();
				parcel.setId(rs.getString("id"));
				parcel.setStatus(rs.getString("status"));
				parcel.setArrivalDate(rs.getDate("arrivalDate"));
				parcel.setArrivalTime(rs.getTime("arrivalTime"));
				parcel.setPickupDate(rs.getDate("pickupDate"));
				parcel.setPickupTime(rs.getTime("pickupTime"));
				parcel.setCharge(rs.getDouble("charge"));
				parcel.setStudent(StudentDAO.get(student));
				parcel.setFeedback(FeedbackDAO.get(feedback));
				
				parcelList.add(parcel);
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return parcelList;
	}
	
	// Required input: student.id
	public static ArrayList<Parcel> getAll(Student student) {
		ArrayList<Parcel> parcelList = new ArrayList<Parcel>();
		int studentId = student.getId();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel WHERE studentId=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, studentId);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				student = new Student();
				student.setId(rs.getInt("studentId"));
				student.setAccount(new Account());
				
				Feedback feedback = new Feedback();
				feedback.setId(rs.getInt("feedbackId"));
				
				Parcel parcel = new Parcel();
				parcel.setId(rs.getString("id"));
				parcel.setStatus(rs.getString("status"));
				parcel.setArrivalDate(rs.getDate("arrivalDate"));
				parcel.setArrivalTime(rs.getTime("arrivalTime"));
				parcel.setPickupDate(rs.getDate("pickupDate"));
				parcel.setPickupTime(rs.getTime("pickupTime"));
				parcel.setCharge(rs.getDouble("charge"));
				parcel.setStudent(StudentDAO.get(student));
				parcel.setFeedback(FeedbackDAO.get(feedback));
				
				parcelList.add(parcel);
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return parcelList;
	}
	
	// Required input: id
	public static Parcel get(Parcel parcel) {
		String id = parcel.getId();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, id);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				Student student = new Student();
				student.setId(rs.getInt("studentId"));
				student.setAccount(new Account());
				
				Feedback feedback = new Feedback();
				feedback.setId(rs.getInt("feedbackId"));
				
				parcel.setId(rs.getString("id"));
				parcel.setStatus(rs.getString("status"));
				parcel.setArrivalDate(rs.getDate("arrivalDate"));
				parcel.setArrivalTime(rs.getTime("arrivalTime"));
				parcel.setPickupDate(rs.getDate("pickupDate"));
				parcel.setPickupTime(rs.getTime("pickupTime"));
				parcel.setCharge(rs.getDouble("charge"));
				parcel.setStudent(StudentDAO.get(student));
				parcel.setFeedback(FeedbackDAO.get(feedback));
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return parcel;
	}
	
	// Required input: id, charge, student.id
	public static void add(Parcel parcel) {
		String id = parcel.getId();
		double charge = parcel.getCharge();
		Student student = parcel.getStudent();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "INSERT INTO parcel(id, charge, studentId) VALUES (?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, id);
			ps.setDouble(2, charge);
			ps.setInt(3, student.getId());
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: id, charge, student.id
	public static void update(Parcel parcel) {
		String id = parcel.getId();
		double charge = parcel.getCharge();
		Student student = parcel.getStudent();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE parcel SET charge=?, studentId=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setDouble(1, charge);
			ps.setInt(2, student.getId());
			ps.setString(3, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: id, status
	public static void updateStatus(Parcel parcel) {
		String id = parcel.getId();
		String status = parcel.getStatus();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE parcel SET status=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, status);
			ps.setString(2, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: id, feedback.id
	public static void updateFeedback(Parcel parcel) {
		String id = parcel.getId();
		Feedback feedback = parcel.getFeedback();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE parcel SET feedbackId=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, feedback.getId());
			ps.setString(2, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: query
	public static ArrayList<Parcel> search(String query) {
		ArrayList<Parcel> parcelList = new ArrayList<Parcel>();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel WHERE id LIKE '%" + query + "%'";
			PreparedStatement ps = con.prepareStatement(sql);
			// ps.setString(1, query);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Student student = new Student();
				student.setId(rs.getInt("studentId"));
				student.setAccount(new Account());
				
				Feedback feedback = new Feedback();
				feedback.setId(rs.getInt("feedbackId"));
				
				Parcel parcel = new Parcel();
				parcel.setId(rs.getString("id"));
				parcel.setStatus(rs.getString("status"));
				parcel.setArrivalDate(rs.getDate("arrivalDate"));
				parcel.setArrivalTime(rs.getTime("arrivalTime"));
				parcel.setPickupDate(rs.getDate("pickupDate"));
				parcel.setPickupTime(rs.getTime("pickupTime"));
				parcel.setCharge(rs.getDouble("charge"));
				parcel.setStudent(StudentDAO.get(student));
				parcel.setFeedback(FeedbackDAO.get(feedback));
				
				parcelList.add(parcel);
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return parcelList;
	}
	
	// Required input: id, pickupDate, pickupTime
	public static void arrangePickupTime(Parcel parcel) {
		String id = parcel.getId();
		Date pickupDate = parcel.getPickupDate();
		Time pickupTime = parcel.getPickupTime();
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "UPDATE parcel SET status=?, pickupDate=?, pickupTime=? WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, "To pickup");
			ps.setDate(2, pickupDate);
			ps.setTime(3, pickupTime);
			ps.setString(4, id);
			
			ps.executeUpdate();
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Required input: none
	public static ArrayList<Parcel> generateReport() {
		ArrayList<Parcel> parcelList = new ArrayList<Parcel>();
		
		SimpleDateFormat ft = new SimpleDateFormat ("yyyy-MM-dd");
		
		Date now = Date.valueOf(ft.format(new java.util.Date()));
		
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, -1);
		Date lastMonth = Date.valueOf(ft.format(cal.getTime()));
		
		try {
			Connection con = ConnectionManager.getConnection();
			
			String sql = "SELECT * FROM parcel WHERE arrivalDate BETWEEN ? AND ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setDate(1, lastMonth);
			ps.setDate(2, now);
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Parcel parcel = new Parcel();
				parcel.setId(rs.getString("id"));
				parcel.setStatus(rs.getString("status"));
				parcel.setArrivalDate(rs.getDate("arrivalDate"));
				parcel.setArrivalTime(rs.getTime("arrivalTime"));
				parcel.setPickupDate(rs.getDate("pickupDate"));
				parcel.setPickupTime(rs.getTime("pickupTime"));
				parcel.setCharge(rs.getDouble("charge"));
				
				parcelList.add(parcel);
			}
			
			con.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}
		
		return parcelList;
	}
}

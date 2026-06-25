package parcelCollection.model;

import java.sql.Date;
import java.sql.Time;

public class Parcel {
	private String id;
	private String status;
	private Date arrivalDate;
	private Time arrivalTime;
	private Date pickupDate;
	private Time pickupTime;
	private double charge;
	private Student student;
	private Feedback feedback;
	
	public Parcel() {
		super();
	}
	
	public Parcel(String id, String status, Date arrivalDate, Time arrivalTime, Date pickupDate, Time pickupTime,
			double charge, Student student, Feedback feedback) {
		super();
		this.id = id;
		this.status = status;
		this.arrivalDate = arrivalDate;
		this.arrivalTime = arrivalTime;
		this.pickupDate = pickupDate;
		this.pickupTime = pickupTime;
		this.charge = charge;
		this.student = student;
		this.feedback = feedback;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public Date getArrivalDate() {
		return arrivalDate;
	}
	
	public void setArrivalDate(Date arrivalDate) {
		this.arrivalDate = arrivalDate;
	}
	
	public Time getArrivalTime() {
		return arrivalTime;
	}
	
	public void setArrivalTime(Time arrivalTime) {
		this.arrivalTime = arrivalTime;
	}
	
	public Date getPickupDate() {
		return pickupDate;
	}
	
	public void setPickupDate(Date pickupDate) {
		this.pickupDate = pickupDate;
	}
	
	public Time getPickupTime() {
		return pickupTime;
	}
	
	public void setPickupTime(Time pickupTime) {
		this.pickupTime = pickupTime;
	}
	
	public double getCharge() {
		return charge;
	}
	
	public void setCharge(double charge) {
		this.charge = charge;
	}
	
	public Student getStudent() {
		return student;
	}
	
	public void setStudent(Student student) {
		this.student = student;
	}
	
	public Feedback getFeedback() {
		return feedback;
	}
	
	public void setFeedback(Feedback feedback) {
		this.feedback = feedback;
	}
}

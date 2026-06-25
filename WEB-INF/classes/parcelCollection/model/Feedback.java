package parcelCollection.model;

import java.sql.Date;
import java.sql.Time;

public class Feedback {
	private int id;
	private String text;
	private Date uploadDate;
	private Time uploadTime;
	
	public Feedback() {
		super();
	}
	
	public Feedback(int id, String text, Date uploadDate, Time uploadTime) {
		super();
		this.id = id;
		this.text = text;
		this.uploadDate = uploadDate;
		this.uploadTime = uploadTime;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getText() {
		return text;
	}
	
	public void setText(String text) {
		this.text = text;
	}
	
	public Date getUploadDate() {
		return uploadDate;
	}
	
	public void setUploadDate(Date uploadDate) {
		this.uploadDate = uploadDate;
	}
	
	public Time getUploadTime() {
		return uploadTime;
	}
	
	public void setUploadTime(Time uploadTime) {
		this.uploadTime = uploadTime;
	}
}

package parcelCollection.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import parcelCollection.dao.FeedbackDAO;
import parcelCollection.dao.ParcelDAO;
import parcelCollection.dao.StudentDAO;
import parcelCollection.model.Account;
import parcelCollection.model.Feedback;
import parcelCollection.model.Parcel;
import parcelCollection.model.Student;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.time.LocalTime;

/**
 * Servlet implementation class StudentParcelController
 */
public class StudentParcelController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentParcelController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String action = request.getParameter("action");
		
		if(action.equals("viewParcels")) {
			HttpSession session = request.getSession();
			
			String email = (String) session.getAttribute("currentSession");
			
			Account account = new Account();
			account.setEmail(email);
			
			Student student = new Student();
			student.setAccount(account);
			student = StudentDAO.get(student);
			
			request.setAttribute("parcels", ParcelDAO.getAll(student));
			
			view = request.getRequestDispatcher("student/viewParcels.jsp");
		} else if(action.equals("arrangePickupTime")) {
			String id = request.getParameter("id");
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			
			request.setAttribute("parcel", ParcelDAO.get(parcel));
			
			view = request.getRequestDispatcher("student/arrangePickupTime.jsp");
		} else if(action.equals("writeFeedback")) {
			String id = request.getParameter("id");
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			
			request.setAttribute("parcel", ParcelDAO.get(parcel));
			
			view = request.getRequestDispatcher("student/writeFeedback.jsp");
		}
		
		view.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		
		String action = request.getParameter("action");
		
		if(action.equals("searchParcel")) {
			String query = request.getParameter("query");
			
			if(!query.isBlank()) {
				request.setAttribute("parcels", ParcelDAO.search(query));
			} else {
				request.setAttribute("parcels", ParcelDAO.getAll());
			}
			
			view = request.getRequestDispatcher("student/viewParcels.jsp");
		} else if(action.equals("arrangePickupTime")) {
			String id = request.getParameter("id");
			Date pickupDate = Date.valueOf(request.getParameter("pickupDate"));
			Time pickupTime = Time.valueOf(request.getParameter("pickupTime"));
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel.setPickupDate(pickupDate);
			parcel.setPickupTime(pickupTime);
			
			ParcelDAO.arrangePickupTime(parcel);
			
			HttpSession session = request.getSession();
			
			String email = (String) session.getAttribute("currentSession");
			
			Account account = new Account();
			account.setEmail(email);
			
			Student student = new Student();
			student.setAccount(account);
			student = StudentDAO.get(student);
			
			request.setAttribute("parcels", ParcelDAO.getAll(student));
			request.setAttribute("alertSuccess", "Pickup date for Parcel '" + id + "' has been set to '" + pickupDate.toString() + "' at '" + pickupTime.toString() + "' !");
			
			view = request.getRequestDispatcher("student/viewParcels.jsp");
		} else if(action.equals("writeFeedback")) {
			String id = request.getParameter("id");
			String text = request.getParameter("text");
			
			Feedback feedback = new Feedback();
			feedback.setText(text);
			
			FeedbackDAO.add(feedback);
			
			feedback = FeedbackDAO.getLast();
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel.setFeedback(feedback);
			
			ParcelDAO.updateFeedback(parcel);
			
			HttpSession session = request.getSession();
			
			String email = (String) session.getAttribute("currentSession");
			
			Account account = new Account();
			account.setEmail(email);
			
			Student student = new Student();
			student.setAccount(account);
			student = StudentDAO.get(student);
			
			request.setAttribute("parcels", ParcelDAO.getAll(student));
			request.setAttribute("alertSuccess", "Your feedback for Parcel '" + id + "' has been submitted!");
			
			view = request.getRequestDispatcher("student/viewParcels.jsp");
		}
		
		view.forward(request, response);
	}

}

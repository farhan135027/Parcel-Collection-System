package parcelCollection.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import parcelCollection.dao.ParcelDAO;
import parcelCollection.dao.StudentDAO;
import parcelCollection.model.Account;
import parcelCollection.model.Feedback;
import parcelCollection.model.Parcel;
import parcelCollection.model.Student;

import java.io.IOException;

/**
 * Servlet implementation class StaffParcelController
 */
public class StaffParcelController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffParcelController() {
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
			request.setAttribute("selectedParcel", null);
			request.setAttribute("parcels", ParcelDAO.getAll());
			
			view = request.getRequestDispatcher("staff/viewParcels.jsp");
		} else if(action.equals("addParcel")) {
			request.setAttribute("students", StudentDAO.getAll());
			
			view = request.getRequestDispatcher("staff/addParcel.jsp");
		} else if(action.equals("updateParcel")) {
			String id = request.getParameter("id");
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			
			request.setAttribute("parcel", ParcelDAO.get(parcel));
			request.setAttribute("students", StudentDAO.getAll());
			
			view = request.getRequestDispatcher("staff/updateParcel.jsp");
		} else if(action.equals("viewFeedback")) {
			String id = request.getParameter("id");
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel = ParcelDAO.get(parcel);
			
			request.setAttribute("selectedParcel", parcel);
			request.setAttribute("parcels", ParcelDAO.getAll());
			
			view = request.getRequestDispatcher("staff/viewParcels.jsp");
		} else if(action.equals("generateReport")) {
			request.setAttribute("parcels", ParcelDAO.generateReport());
			
			view = request.getRequestDispatcher("staff/report.jsp");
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
			
			view = request.getRequestDispatcher("staff/viewParcels.jsp");
		} else if(action.equals("addParcel")) {
			String id = request.getParameter("id");
			double charge = Double.parseDouble(request.getParameter("charge"));
			
			Student student = new Student();
			student.setId(Integer.parseInt(request.getParameter("student")));
			student.setAccount(new Account());
			student = StudentDAO.get(student);
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel.setCharge(charge);
			parcel.setStudent(student);
			
			if(ParcelDAO.exist(parcel)) {
				request.setAttribute("students", StudentDAO.getAll());
				
				request.setAttribute("alertDanger", "Parcel with the same ID is already exist!<br>Please try again.");
				
				view = request.getRequestDispatcher("staff/addParcel.jsp");
			} else {
				ParcelDAO.add(parcel);
				
				request.setAttribute("parcels", ParcelDAO.getAll());
				
				request.setAttribute("alertSuccess", "Parcel has been added!");
				
				view = request.getRequestDispatcher("staff/viewParcels.jsp");
			}
		} else if(action.equals("updateParcel")) {
			String id = request.getParameter("id");
			double charge = Double.parseDouble(request.getParameter("charge"));
			
			Student student = new Student();
			student.setId(Integer.parseInt(request.getParameter("student")));
			student.setAccount(new Account());
			student = StudentDAO.get(student);
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel.setCharge(charge);
			parcel.setStudent(student);
			
			ParcelDAO.update(parcel);
			
			request.setAttribute("parcels", ParcelDAO.getAll());
			
			request.setAttribute("alertSuccess", "Parcel '" + id + "' has been updated!");
			
			view = request.getRequestDispatcher("staff/viewParcels.jsp");
		} else if(action.equals("updateParcelStatus")) {
			String id = request.getParameter("id");
			String status = request.getParameter("status");
			
			Parcel parcel = new Parcel();
			parcel.setId(id);
			parcel.setStatus(status);
			
			ParcelDAO.updateStatus(parcel);
			
			request.setAttribute("parcels", ParcelDAO.getAll());
			
			request.setAttribute("alertSuccess", "Parcel " + id + " has been set to '" + status + "'!");
			
			view = request.getRequestDispatcher("staff/viewParcels.jsp");
		}
		
		view.forward(request, response);
	}

}

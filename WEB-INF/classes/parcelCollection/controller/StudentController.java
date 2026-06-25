package parcelCollection.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import parcelCollection.dao.AccountDAO;
import parcelCollection.dao.StaffDAO;
import parcelCollection.dao.StudentDAO;
import parcelCollection.model.Account;
import parcelCollection.model.Staff;
import parcelCollection.model.Student;

import java.io.IOException;

/**
 * Servlet implementation class StudentController
 */
public class StudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentController() {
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
		
		if(action.equals("viewProfile")) {
			HttpSession session = request.getSession();
			String email = (String) session.getAttribute("currentSession");
			
			Account account = new Account();
			account.setEmail(email);
			
			Student student = new Student();
			student.setAccount(account);
			
			request.setAttribute("student", StudentDAO.get(student));
			
			view = request.getRequestDispatcher("student/profile.jsp");
		} else if(action.equals("updateProfile")) {
			int id = Integer.parseInt(request.getParameter("id"));
			
			Student student = new Student();
			student.setId(id);
			student.setAccount(new Account());
			
			request.setAttribute("student", StudentDAO.get(student));
			
			view = request.getRequestDispatcher("student/updateProfile.jsp");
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

		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		String phoneNumber = request.getParameter("phoneNumber");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String currentPassword = request.getParameter("currentPassword");
		String newPassword = request.getParameter("newPassword");
		String confirmNewPassword = request.getParameter("confirmNewPassword");
		
		Student student = null;
		
		if(action.equals("update")) {
			student = new Student();
			student.setId(id);
			student.setPhoneNumber(phoneNumber);
			student.setAddress(address);
			student.setName(name);
			
			StudentDAO.update(student);
			
			request.setAttribute("alertSuccess", "Your profile has been updated!");
			
			view = request.getRequestDispatcher("student/profile.jsp");
		} else if(action.equals("updatePassword")) {
			if(!newPassword.equals(confirmNewPassword)) {
				request.setAttribute("alertDanger", "Passwords do not match!<br>Please try again.");
				
				view = request.getRequestDispatcher("student/updateProfile.jsp");
			} else {
				Account account = new Account();
				account.setEmail(email);
				account.setPassword(currentPassword);
				
				if(!AccountDAO.validate(account)) {
					request.setAttribute("alertDanger", "Wrong password!<br>Please try again.");
					
					view = request.getRequestDispatcher("student/updateProfile.jsp");
				} else {
					account = new Account();
					account.setEmail(email);
					account.setPassword(newPassword);
					
					AccountDAO.update(account);
					
					request.setAttribute("alertSuccess", "Your password has been updated!");
					
					view = request.getRequestDispatcher("student/profile.jsp");
				}
			}
		}
		
		student = new Student();
		student.setId(id);
		student.setAccount(new Account());
		
		request.setAttribute("student", StudentDAO.get(student));
		
		view.forward(request, response);
	}

}

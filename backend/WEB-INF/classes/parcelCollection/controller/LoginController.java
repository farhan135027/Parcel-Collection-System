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
 * Servlet implementation class LoginController
 */
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
	
	/**
     * @see HttpServlet#HttpServlet()
     */
    public LoginController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		
		String role = request.getParameter("role");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		Account account = new Account(email, password);
		
		if(!AccountDAO.validate(account)) {
			request.setAttribute("alertDanger", "Invalid staff credentials!<br>Please try again.");
			
			view = request.getRequestDispatcher("index.jsp");
		} else {
			if(role.equals("staff")) {
				Staff staff = new Staff();
				staff.setAccount(account);
				
				if(!StaffDAO.exist(staff)) {
					request.setAttribute("alertDanger", "Invalid staff credentials!<br>Please try again.");
					
					view = request.getRequestDispatcher("index.jsp");
				} else {
					HttpSession session = request.getSession();
					session.setAttribute("currentSession", account.getEmail());
					
					request.setAttribute("staff", StaffDAO.get(staff));
					request.setAttribute("alertSuccess", "You have been logged in.");
					
					view = request.getRequestDispatcher("staff/profile.jsp");
				}
			} else if(role.equals("student")) {
				Student student = new Student();
				student.setAccount(account);
				
				if(!StudentDAO.exist(student)) {
					request.setAttribute("alertDanger", "Invalid student credentials!<br>Please try again.");
					
					view = request.getRequestDispatcher("index.jsp");
				} else {
					HttpSession session = request.getSession();
					session.setAttribute("currentSession", account.getEmail());
					
					request.setAttribute("student", StudentDAO.get(student));
					request.setAttribute("alertSuccess", "You have been logged in.");
					
					view = request.getRequestDispatcher("student/profile.jsp");
				}
			}
		}
		
		view.forward(request, response);
	}

}

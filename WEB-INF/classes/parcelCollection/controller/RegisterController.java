package parcelCollection.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import parcelCollection.dao.AccountDAO;
import parcelCollection.dao.StaffDAO;
import parcelCollection.dao.StudentDAO;
import parcelCollection.model.Account;
import parcelCollection.model.Staff;
import parcelCollection.model.Student;

import java.io.IOException;

/**
 * Servlet implementation class RegisterController
 */
public class RegisterController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
	
	/**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterController() {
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
		String name = request.getParameter("name");
		String staffId = request.getParameter("staffId");
		String studentId = request.getParameter("studentId");
		String phoneNumber = request.getParameter("phoneNumber");
		String address = request.getParameter("address");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		Account account = new Account(email, password);
		
		// Before check account, check password if match with the rules.
		
		if(AccountDAO.exist(account)) {
			request.setAttribute("alertDanger", "Account with the same email has been registered already.<br>Please try again.");
			
			view = request.getRequestDispatcher("register.jsp");
		} else {
			if(role.equals("staff")) {
				Staff staff = new Staff(Integer.parseInt(staffId), name, account);
				
				if(StaffDAO.exist(staff)) {
					request.setAttribute("alertDanger", "Staff with the same ID has been registered already.<br>Please try again.");
					
					view = request.getRequestDispatcher("register.jsp");
				} else {
					AccountDAO.add(account);
					StaffDAO.add(staff);
					
					request.setAttribute("alertSuccess", "You have been registered.");
					
					view = request.getRequestDispatcher("index.jsp");
				}
			} else if(role.equals("student")) {
				Student student = new Student(Integer.parseInt(studentId), name, phoneNumber, address, account);
				
				if(StudentDAO.exist(student)) {
					request.setAttribute("alertDanger", "Student with the same ID has been registered already.<br>Please try again.");
					
					view = request.getRequestDispatcher("register.jsp");
				} else {
					AccountDAO.add(account);
					StudentDAO.add(student);
					
					request.setAttribute("alertSuccess", "You have been registered.");
					
					view = request.getRequestDispatcher("index.jsp");
				}
			}
		}
		
		view.forward(request, response);
	}

}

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
import parcelCollection.model.Account;
import parcelCollection.model.Staff;

import java.io.IOException;

/**
 * Servlet implementation class StaffController
 */
public class StaffController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private RequestDispatcher view;
	
	/**
     * @see HttpServlet#HttpServlet()
     */
    public StaffController() {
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
			
			Staff staff = new Staff();
			staff.setAccount(account);
			
			request.setAttribute("staff", StaffDAO.get(staff));
			
			view = request.getRequestDispatcher("staff/profile.jsp");
		} else if(action.equals("updateProfile")) {
			int id = Integer.parseInt(request.getParameter("id"));
			
			Staff staff = new Staff();
			staff.setId(id);
			staff.setAccount(new Account());
			
			request.setAttribute("staff", StaffDAO.get(staff));
			
			view = request.getRequestDispatcher("staff/updateProfile.jsp");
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
		String email = request.getParameter("email");
		String currentPassword = request.getParameter("currentPassword");
		String newPassword = request.getParameter("newPassword");
		String confirmNewPassword = request.getParameter("confirmNewPassword");
		
		Staff staff = null;
		
		if(action.equals("update")) {
			staff = new Staff();
			staff.setId(id);
			staff.setName(name);
			
			StaffDAO.update(staff);
			
			request.setAttribute("alertSuccess", "Your name has been updated!");
			
			view = request.getRequestDispatcher("staff/profile.jsp");
		} else if(action.equals("updatePassword")) {
			if(!newPassword.equals(confirmNewPassword)) {
				request.setAttribute("alertDanger", "Passwords do not match!<br>Please try again.");
				
				view = request.getRequestDispatcher("staff/updateProfile.jsp");
			} else {
				Account account = new Account();
				account.setEmail(email);
				account.setPassword(currentPassword);
				
				if(!AccountDAO.validate(account)) {
					request.setAttribute("alertDanger", "Wrong password!<br>Please try again.");
					
					view = request.getRequestDispatcher("staff/updateProfile.jsp");
				} else {
					account = new Account();
					account.setEmail(email);
					account.setPassword(newPassword);
					
					AccountDAO.update(account);
					
					request.setAttribute("alertSuccess", "Your password has been updated!");
					
					view = request.getRequestDispatcher("staff/profile.jsp");
				}
			}
		}
		
		staff = new Staff();
		staff.setId(id);
		staff.setAccount(new Account());
		
		request.setAttribute("staff", StaffDAO.get(staff));
		
		view.forward(request, response);
	}

}

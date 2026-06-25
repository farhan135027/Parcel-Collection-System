<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
if(session.getAttribute("currentSession")==null) {
	response.sendRedirect("/ParcelCollection/index.jsp");
}
%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>UiTM Parcel Collection System</title>
		<link href="bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
		<script type="text/javascript" src="bootstrap/js/bootstrap.min.js"></script>
	</head>
	<body>
		<jsp:include page="../brand.jsp"></jsp:include>
  		<jsp:include page="nav.jsp"></jsp:include>
		<div class="container mt-4 mb-5"">
			<h2 class="h3 mb-3 fw-normal">Update Profile</h2>
			<form action="StudentController" method="post">
            	<input type="hidden" name="action" value="update">
				<input type="hidden" name="id" value="${student.id }">
           		<div class="mb-3">
					<label for="name" class="form-label">Name</label>
					<input type="text" name="name" class="form-control" id="name" value="${student.name }" required>
		        </div>
           		<div class="mb-3">
					<label for="phoneNumber" class="form-label">Phone Number</label>
					<input type="text" name="phoneNumber" class="form-control" id="phoneNumber" value="${student.phoneNumber }" required>
		        </div>
           		<div class="mb-2">
					<label for="address" class="form-label">Address</label>
					<input type="text" name="address" class="form-control" id="address" value="${student.address }" required>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white;"><path d="M21 7v12q0 .825-.587 1.413Q19.825 21 19 21H5q-.825 0-1.413-.587Q3 19.825 3 19V5q0-.825.587-1.413Q4.175 3 5 3h12Zm-9 11q1.25 0 2.125-.875T15 15q0-1.25-.875-2.125T12 12q-1.25 0-2.125.875T9 15q0 1.25.875 2.125T12 18Zm-6-8h9V6H6Z"/></svg>
           				Save
       				</button>
       			</div>
           	</form>
			<hr class="my-5">
			<h2 class="h3 mb-3 fw-normal">Update Password</h2>
           	<jsp:include page="../alert.jsp"></jsp:include>
           	<form action="StudentController" method="post">
            	<input type="hidden" name="action" value="updatePassword">
				<input type="hidden" name="id" value="${student.id }">
				<input type="hidden" name="email" value="${student.account.email }">
           		<div class="mb-3">
					<label for="currentPassword" class="form-label">Current Password</label>
					<input type="password" name="currentPassword" class="form-control" id="currentPassword" required>
		        </div>
           		<div class="mb-3">
					<label for="newPassword" class="form-label">New Password</label>
					<input type="password" name="newPassword" class="form-control" id="newPassword" required>
		        </div>
           		<div class="mb-2">
					<label for="confirmNewPassword" class="form-label">Confirm New Password</label>
					<input type="password" name="confirmNewPassword" class="form-control" id="confirmNewPassword" required>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white;"><path d="M21 7v12q0 .825-.587 1.413Q19.825 21 19 21H5q-.825 0-1.413-.587Q3 19.825 3 19V5q0-.825.587-1.413Q4.175 3 5 3h12Zm-9 11q1.25 0 2.125-.875T15 15q0-1.25-.875-2.125T12 12q-1.25 0-2.125.875T9 15q0 1.25.875 2.125T12 18Zm-6-8h9V6H6Z"/></svg>
           				Save
       				</button>
       			</div>
           	</form>
		</div>
	</body>
</html>
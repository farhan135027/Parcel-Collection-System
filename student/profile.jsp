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
		<div class="container mt-4">
			<c:if test="${alertSuccess != null }">
	 		<div class="alert alert-success d-flex align-items-center" role="alert">
				<div>
					<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: #5bb58c"><path d="m10.6 16.6 7.05-7.05-1.4-1.4-5.65 5.65-2.85-2.85-1.4 1.4ZM12 22q-2.075 0-3.9-.788-1.825-.787-3.175-2.137-1.35-1.35-2.137-3.175Q2 14.075 2 12t.788-3.9q.787-1.825 2.137-3.175 1.35-1.35 3.175-2.138Q9.925 2 12 2t3.9.787q1.825.788 3.175 2.138 1.35 1.35 2.137 3.175Q22 9.925 22 12t-.788 3.9q-.787 1.825-2.137 3.175-1.35 1.35-3.175 2.137Q14.075 22 12 22Z"/></svg>
				</div>
				<p class="my-0" style="text-align: left; margin-left: 12px;">${alertSuccess }</p>
			</div>
	 		</c:if>
			<h2 class="h3 mb-3 fw-normal">Profile</h2>
			<div class="mb-3">
				<label for="name" class="form-label">Name</label>
				<input type="text" class="form-control" id="name" value="${student.name }" readonly>
	        </div>
	        <div class="mb-3">
				<label for="id" class="form-label">Staff ID</label>
				<input type="number" class="form-control" id="id" value="${student.id }" readonly>
	        </div>
	        <div class="mb-3">
				<label for="phoneNumber" class="form-label">Phone Number</label>
				<input type="text" class="form-control" id="phoneNumber" value="${student.phoneNumber }" readonly>
	        </div>
	        <div class="mb-3">
				<label for="address" class="form-label">Address</label>
				<input type="text" class="form-control" id="address" value="${student.address }" readonly>
	        </div>
	        <div class="mb-2">
				<label for="email" class="form-label">Email</label>
				<input type="email" class="form-control" id="email" value="${student.account.email }" readonly>
	        </div>
			<div class="d-flex justify-content-end">
				<a href="StudentController?action=updateProfile&id=${student.id }" class="btn btn-primary my-2">
					<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M12 21q-1.875 0-3.512-.712-1.638-.713-2.85-1.926-1.213-1.212-1.926-2.85Q3 13.875 3 12t.712-3.513q.713-1.637 1.926-2.85 1.212-1.212 2.85-1.925Q10.125 3 12 3q2.05 0 3.888.875Q17.725 4.75 19 6.35V4h2v6h-6V8h2.75q-1.025-1.4-2.525-2.2Q13.725 5 12 5 9.075 5 7.038 7.037 5 9.075 5 12q0 2.925 2.038 4.962Q9.075 19 12 19q2.625 0 4.587-1.7Q18.55 15.6 18.9 13h2.05q-.375 3.425-2.937 5.712Q15.45 21 12 21Zm2.8-4.8L11 12.4V7h2v4.6l3.2 3.2Z"/></svg>
					Update Profile
				</a>
			</div>
		</div>
	</body>
</html>
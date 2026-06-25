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
			<h2 class="h3 mb-3 fw-normal">Add Parcel</h2>
			<jsp:include page="../alert.jsp"></jsp:include>
			<form action="StaffParcelController" method="post">
            	<input type="hidden" name="action" value="addParcel">
           		<div class="mb-3">
					<label for="id" class="form-label">ID</label>
					<input type="text" name="id" class="form-control" id="id" required>
		        </div>
           		<div class="mb-3">
					<label for="charge" class="form-label">Charge (RM)</label>
					<input type="number" name="charge" class="form-control" id="charge" min="0" value="1" step="0.01" required>
		        </div>
		        <div class="mb-3">
					<label for="student" class="form-label">Student</label>
			        <select class="form-select" name="student" id="student" required>
			        	<c:forEach items="${students }" var="s">
	                	<option value="${s.id }">${s.id } - ${s.name }</option>
	                	</c:forEach>
	              	</select>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M11 19v-6H5v-2h6V5h2v6h6v2h-6v6Z"/></svg>
           				Add
       				</button>
       			</div>
           	</form>
		</div>
	</body>
</html>
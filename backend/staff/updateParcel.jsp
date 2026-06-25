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
		<div class="container mt-4 mb-5">
			<h2 class="h3 mb-3 fw-normal">Update Parcel</h2>
			<form action="StaffParcelController" method="post">
            	<input type="hidden" name="action" value="updateParcel">
           		<div class="mb-3">
					<label for="id" class="form-label">ID</label>
					<input type="text" name="id" class="form-control" id="id" value="${parcel.id }" readonly>
		        </div>
           		<div class="mb-3">
					<label for="charge" class="form-label">Charge (RM)</label>
					<input type="number" name="charge" class="form-control" id="charge" min="0" value="${parcel.charge }" step="0.01" required>
		        </div>
		        <div class="mb-3">
					<label for="student" class="form-label">Student</label>
			        <select class="form-select" name="student" id="student" required>
			        	<c:forEach items="${students }" var="s">
	                	<option value="${s.id }" ${s.id == parcel.student.id ? "selected" : "" }>${s.id } - ${s.name }</option>
	                	</c:forEach>
	              	</select>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M12 21q-1.875 0-3.512-.712-1.638-.713-2.85-1.926-1.213-1.212-1.926-2.85Q3 13.875 3 12t.712-3.513q.713-1.637 1.926-2.85 1.212-1.212 2.85-1.925Q10.125 3 12 3q2.05 0 3.888.875Q17.725 4.75 19 6.35V4h2v6h-6V8h2.75q-1.025-1.4-2.525-2.2Q13.725 5 12 5 9.075 5 7.038 7.037 5 9.075 5 12q0 2.925 2.038 4.962Q9.075 19 12 19q2.625 0 4.587-1.7Q18.55 15.6 18.9 13h2.05q-.375 3.425-2.937 5.712Q15.45 21 12 21Zm2.8-4.8L11 12.4V7h2v4.6l3.2 3.2Z"/></svg>
           				Update
       				</button>
       			</div>
           	</form>
           	<hr class="my-5">
           	<h2 class="h3 mb-3 fw-normal">Update Pickup Status</h2>
			<form action="StaffParcelController" method="post">
            	<input type="hidden" name="action" value="updateParcelStatus">
				<input type="hidden" name="id" value="${parcel.id }">
           		<div class="mb-3">
					<label for="status" class="form-label">Status</label>
			        <select class="form-select" name="status" id="status" required>
			        	<option value="New" ${parcel.status == "New" ? "selected" : "" }>New</option>
						<option value="To pickup" ${parcel.status == "To pickup" ? "selected" : "" }>To pickup</option>
						<option value="Claimed" ${parcel.status == "Claimed" ? "selected" : "" }>Claimed</option>
						<option value="Disclaimed" ${parcel.status == "Disclaimed" ? "selected" : "" }>Disclaimed</option>
	              	</select>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M12 21q-1.875 0-3.512-.712-1.638-.713-2.85-1.926-1.213-1.212-1.926-2.85Q3 13.875 3 12t.712-3.513q.713-1.637 1.926-2.85 1.212-1.212 2.85-1.925Q10.125 3 12 3q2.05 0 3.888.875Q17.725 4.75 19 6.35V4h2v6h-6V8h2.75q-1.025-1.4-2.525-2.2Q13.725 5 12 5 9.075 5 7.038 7.037 5 9.075 5 12q0 2.925 2.038 4.962Q9.075 19 12 19q2.625 0 4.587-1.7Q18.55 15.6 18.9 13h2.05q-.375 3.425-2.937 5.712Q15.45 21 12 21Zm2.8-4.8L11 12.4V7h2v4.6l3.2 3.2Z"/></svg>
           				Update
       				</button>
       			</div>
           	</form>
		</div>
	</body>
</html>
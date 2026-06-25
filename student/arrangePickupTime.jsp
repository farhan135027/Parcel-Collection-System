<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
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
			<h2 class="h3 mb-3 fw-normal">Arrange Pickup Time</h2>
			<form action="StudentParcelController" method="post">
            	<input type="hidden" name="action" value="arrangePickupTime">
				<input type="hidden" name="id" value="${parcel.id }">
           		<div class="mb-3">
					<label for="pickupDate" class="form-label">pickupDate</label>
					<input type="date" name="pickupDate" class="form-control" id="pickupDate" value="${parcel.pickupDate }" required>
		        </div>
           		<div class="mb-3">
					<label for="pickupTime" class="form-label">pickupTime</label>
					<input type="time" name="pickupTime" class="form-control" id="pickupTime" value="${parcel.pickupTime }" step="1" required>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white;"><path d="m15.3 16.7 1.4-1.4-3.7-3.7V7h-2v5.4ZM12 22q-2.075 0-3.9-.788-1.825-.787-3.175-2.137-1.35-1.35-2.137-3.175Q2 14.075 2 12t.788-3.9q.787-1.825 2.137-3.175 1.35-1.35 3.175-2.138Q9.925 2 12 2t3.9.787q1.825.788 3.175 2.138 1.35 1.35 2.137 3.175Q22 9.925 22 12t-.788 3.9q-.787 1.825-2.137 3.175-1.35 1.35-3.175 2.137Q14.075 22 12 22Z"/></svg>
           				Arrange
       				</button>
       			</div>
           	</form>
		</div>
	</body>
</html>
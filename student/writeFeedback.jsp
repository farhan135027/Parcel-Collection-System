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
		<!-- <p>Write Feedback</p>
		<form action="StudentParcelController" method="post">
			<input type="hidden" name="action" value="writeFeedback">
			
			<input type="text" name="id" value="${parcel.id }" readonly>
			<input type="text" name="text">
			<input type="submit" value="Submit">
		</form> -->
		<div class="container mt-4 mb-5"">
			<h2 class="h3 mb-3 fw-normal">Write Feedback</h2>
			<form action="StudentParcelController" method="post">
            	<input type="hidden" name="action" value="writeFeedback">
           		<div class="mb-3">
					<label for="id" class="form-label">Parcel ID</label>
					<input type="text" name="id" class="form-control" id="id" value="${parcel.id }" readonly>
		        </div>
           		<div class="mb-3">
					<label for="text" class="form-label">Your Feedback</label>
					<textarea name="text" id="text" class="form-control" required></textarea>
		        </div>
		        <div class="d-flex justify-content-end">
           			<button type="submit" class="btn btn-primary">
           				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white;"><path d="M3 20v-6l8-2-8-2V4l19 8Z"/></svg>
           				Submit
       				</button>
       			</div>
           	</form>
		</div>
	</body>
</html>
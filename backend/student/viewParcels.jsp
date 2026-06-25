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
  			<h2 class="h3 mb-3 fw-normal">View Parcels</h2>
  			<jsp:include page="../alert.jsp"></jsp:include>
  			<div class="d-flex flex-wrap justify-content-center">
		        <form action="StudentParcelController" method="post" class="col-12 col-lg-auto mb-2 mb-lg-0 me-lg-auto" role="search">
		        	<input type="hidden" name="action" value="searchParcel">
	          		<div class="d-flex align-items-center">
	          			<input type="search" name="query" id="search" class="form-control" placeholder="Search" aria-label="Search">
		          		<label for="search">
	          				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" class="mx-2"><path d="m19.6 21-6.3-6.3q-.75.6-1.725.95Q10.6 16 9.5 16q-2.725 0-4.612-1.887Q3 12.225 3 9.5q0-2.725 1.888-4.613Q6.775 3 9.5 3t4.613 1.887Q16 6.775 16 9.5q0 1.1-.35 2.075-.35.975-.95 1.725l6.3 6.3ZM9.5 14q1.875 0 3.188-1.312Q14 11.375 14 9.5q0-1.875-1.312-3.188Q11.375 5 9.5 5 7.625 5 6.312 6.312 5 7.625 5 9.5q0 1.875 1.312 3.188Q7.625 14 9.5 14Z"/></svg>
	          			</label>
	          		</div>
		        </form>
	      	</div>
	      	<div class="table-responsive mt-3">
				<table class="table table-striped table-sm text-center">
					<thead>
						<tr>
							<th scope="col">ID</th>
							<th scope="col">Status</th>
							<th scope="col">Pickup Date</th>
							<th scope="col">Pickup Time</th>
							<th scope="col">Charge (RM)</th>
							<th scope="col">Feedback</th>
							<th scope="col">Action</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${parcels }" var="p">
						<tr>
							<td>${p.id }</td>
							<td>${p.status }</td>
							<td>${p.pickupDate != null ? p.pickupDate : "-"}</td>
							<td>${p.pickupTime != null ? p.pickupTime : "-"}</td>
							<td>${p.charge }</td>
							<td>${p.feedback.text }</td>
							<td>
								<c:if test="${p.status != 'Claimed'}">
								<c:if test="${p.status != 'Disclaimed'}">
								<a href="StudentParcelController?action=arrangePickupTime&id=${p.id }">
									<button type="button" class="btn btn-primary">
										<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white;"><path d="m15.3 16.7 1.4-1.4-3.7-3.7V7h-2v5.4ZM12 22q-2.075 0-3.9-.788-1.825-.787-3.175-2.137-1.35-1.35-2.137-3.175Q2 14.075 2 12t.788-3.9q.787-1.825 2.137-3.175 1.35-1.35 3.175-2.138Q9.925 2 12 2t3.9.787q1.825.788 3.175 2.138 1.35 1.35 2.137 3.175Q22 9.925 22 12t-.788 3.9q-.787 1.825-2.137 3.175-1.35 1.35-3.175 2.137Q14.075 22 12 22Z"/></svg>
										Arrange Pickup Time
									</button>
								</a>
								</c:if>
								</c:if>
								<c:if test="${p.feedback.id == 0 }">
								<c:if test="${p.status == 'Claimed' }">
								<a href="StudentParcelController?action=writeFeedback&id=${p.id }">
									<button type="button" class="feedbackButton btn btn-outline-secondary">
										<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24"><path d="M10.5 14H18v-2h-5.5ZM6 14h2.45l5.9-5.85q.15-.15.15-.375t-.15-.375L12.6 5.65q-.15-.15-.375-.15t-.375.15L6 11.55Zm-4 8V4q0-.825.588-1.413Q3.175 2 4 2h16q.825 0 1.413.587Q22 3.175 22 4v12q0 .825-.587 1.413Q20.825 18 20 18H6Z"/></svg>
										Write Feedback
									</button>
								</a>
								</c:if>
								</c:if>
							</td>
						</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
  		</div>
	</body>
</html>
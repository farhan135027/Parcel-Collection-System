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
		<script type="text/javascript">
		function closeModalSheet() {
			var modalSheet = document.getElementById("modalSheet");
			modalSheet.style.visibility = "hidden";
		}
		</script>
	</head>
	<body>
		<jsp:include page="../brand.jsp"></jsp:include>
  		<jsp:include page="nav.jsp"></jsp:include>
  		<c:if test="${selectedParcel != null }">
		<div class="modal modal-sheet position-fixed d-block py-5" tabindex="-1" role="dialog" id="modalSheet">
			<div class="modal-dialog" role="document">
				<div class="modal-content rounded-4 shadow">
					<div class="modal-header border-bottom-0">
						<h1 class="modal-title fs-5">
							<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24"><path d="M9 14.25q-.525 0-.887-.363-.363-.362-.363-.887t.363-.887q.362-.363.887-.363t.887.363q.363.362.363.887t-.363.887q-.362.363-.887.363Zm6 0q-.525 0-.887-.363-.363-.362-.363-.887t.363-.887q.362-.363.887-.363t.887.363q.363.362.363.887t-.363.887q-.362.363-.887.363ZM12 20q3.35 0 5.675-2.325Q20 15.35 20 12q0-.6-.075-1.163-.075-.562-.275-1.087-.525.125-1.05.188-.525.062-1.1.062-2.275 0-4.3-.975T9.75 6.3q-.8 1.95-2.287 3.388Q5.975 11.125 4 11.85V12q0 3.35 2.325 5.675Q8.65 20 12 20Zm0 2q-2.075 0-3.9-.788-1.825-.787-3.175-2.137-1.35-1.35-2.137-3.175Q2 14.075 2 12t.788-3.9q.787-1.825 2.137-3.175 1.35-1.35 3.175-2.138Q9.925 2 12 2t3.9.787q1.825.788 3.175 2.138 1.35 1.35 2.137 3.175Q22 9.925 22 12t-.788 3.9q-.787 1.825-2.137 3.175-1.35 1.35-3.175 2.137Q14.075 22 12 22Z"/></svg>
							${selectedParcel.student.name }
						</h1>
						<button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close" onclick="closeModalSheet()"></button>
					</div>
					<div class="modal-body py-0">
						<p>
							<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24"><path d="m12 15 1.55-3.45L17 10l-3.45-1.55L12 5l-1.55 3.45L7 10l3.45 1.55ZM2 22V4q0-.825.588-1.413Q3.175 2 4 2h16q.825 0 1.413.587Q22 3.175 22 4v12q0 .825-.587 1.413Q20.825 18 20 18H6Z"/></svg>
							<b>Parcel ID: ${selectedParcel.id }</b>
						</p>
						<p>${selectedParcel.feedback.text }</p>
					</div>
					<div class="modal-footer flex-column border-top-0">
						<button type="button" class="btn btn-lg btn-secondary w-100 mx-0" data-bs-dismiss="modal" onclick="closeModalSheet()">Close</button>
					</div>
				</div>
			</div>
		</div>
		</c:if>
  		<div class="container mt-4">
  			<h2 class="h3 mb-3 fw-normal">View Parcels</h2>
  			<jsp:include page="../alert.jsp"></jsp:include>
  			<div class="d-flex flex-wrap justify-content-center">
		        <form action="StaffParcelController" method="post" class="col-12 col-lg-auto mb-2 mb-lg-0 me-lg-auto" role="search">
		        	<input type="hidden" name="action" value="searchParcel">
	          		<div class="d-flex align-items-center">
	          			<input type="search" name="query" id="search" class="form-control" placeholder="Search" aria-label="Search">
	          			<label for="search">
	          				<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" class="mx-2"><path d="m19.6 21-6.3-6.3q-.75.6-1.725.95Q10.6 16 9.5 16q-2.725 0-4.612-1.887Q3 12.225 3 9.5q0-2.725 1.888-4.613Q6.775 3 9.5 3t4.613 1.887Q16 6.775 16 9.5q0 1.1-.35 2.075-.35.975-.95 1.725l6.3 6.3ZM9.5 14q1.875 0 3.188-1.312Q14 11.375 14 9.5q0-1.875-1.312-3.188Q11.375 5 9.5 5 7.625 5 6.312 6.312 5 7.625 5 9.5q0 1.875 1.312 3.188Q7.625 14 9.5 14Z"/></svg>
	          			</label>
	          		</div>
		        </form>
	        	<div class="text-end">
		        	<a href="StaffParcelController?action=addParcel">
						<button type="button" class="btn btn-primary mr-1">
							<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M11 19v-6H5v-2h6V5h2v6h6v2h-6v6Z"/></svg>
							Add Parcel
						</button>
					</a>
	          		<a href="StaffParcelController?action=generateReport">
	          			<button type="button" class="btn btn-outline-secondary">
		          			<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24"><path d="M8 18h8v-2H8Zm0-4h8v-2H8Zm-2 8q-.825 0-1.412-.587Q4 20.825 4 20V4q0-.825.588-1.413Q5.175 2 6 2h8l6 6v12q0 .825-.587 1.413Q18.825 22 18 22Zm7-13h5l-5-5Z"/></svg>
		          			Generate Report
		          		</button>
	          		</a>
	        	</div>
	      	</div>
	      	<div class="table-responsive mt-3">
				<table class="table table-striped table-sm text-center">
					<thead>
						<tr>
							<th scope="col">ID</th>
							<th scope="col">Status</th>
							<th scope="col">Arrival Date</th>
							<th scope="col">Arrival Time</th>
							<th scope="col">Pickup Date</th>
							<th scope="col">Pickup Time</th>
							<th scope="col">Charge (RM)</th>
							<th scope="col">Student</th>
							<th scope="col">Action</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${parcels }" var="p">
						<tr>
							<td>${p.id }</td>
							<td>${p.status }</td>
							<td>${p.arrivalDate }</td>
							<td>${p.arrivalTime }</td>
							<td>${p.pickupDate }</td>
							<td>${p.pickupTime }</td>
							<td>${p.charge }</td>
							<td style="text-align: left;">
								<p class="m-0">${p.student.name }</p>
								<p class="m-0">${p.student.phoneNumber }</p>
								<p class="m-0">${p.student.address }</p>
							</td>
							<td>
								<a href="StaffParcelController?action=updateParcel&id=${p.id }">
									<button type="button" class="btn btn-primary">
										<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: white"><path d="M12 21q-1.875 0-3.512-.712-1.638-.713-2.85-1.926-1.213-1.212-1.926-2.85Q3 13.875 3 12t.712-3.513q.713-1.637 1.926-2.85 1.212-1.212 2.85-1.925Q10.125 3 12 3q2.05 0 3.888.875Q17.725 4.75 19 6.35V4h2v6h-6V8h2.75q-1.025-1.4-2.525-2.2Q13.725 5 12 5 9.075 5 7.038 7.037 5 9.075 5 12q0 2.925 2.038 4.962Q9.075 19 12 19q2.625 0 4.587-1.7Q18.55 15.6 18.9 13h2.05q-.375 3.425-2.937 5.712Q15.45 21 12 21Zm2.8-4.8L11 12.4V7h2v4.6l3.2 3.2Z"/></svg>
										Update Parcel
									</button>
								</a>
								<c:if test="${p.feedback.id != 0 }">
								<a href="StaffParcelController?action=viewFeedback&id=${p.id }">
									<button type="button" class="btn btn-outline-secondary">
										<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24"><path d="m12 15 1.55-3.45L17 10l-3.45-1.55L12 5l-1.55 3.45L7 10l3.45 1.55ZM2 22V4q0-.825.588-1.413Q3.175 2 4 2h16q.825 0 1.413.587Q22 3.175 22 4v12q0 .825-.587 1.413Q20.825 18 20 18H6Z"/></svg>
										View Feedback
									</button>
								</a>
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
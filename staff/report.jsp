<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import = "java.io.*,java.util.*" %>
<%@ page import = "javax.servlet.*,java.text.*" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>UiTM Parcel Collection System</title>
		<link href="bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
		<style type="text/css">
		th, td {
			border: 2px solid black;
			padding: 4px 12px;
		}
		</style>
		<script type="text/javascript" src="bootstrap/js/bootstrap.min.js"></script>
		<%
			SimpleDateFormat ft = new SimpleDateFormat ("dd-MM-yyyy");
			
			Date now = new Date();
			
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.MONTH, -1);
			Date lastMonth = cal.getTime();
		%>
	</head>
	<body>
		<jsp:include page="../brand.jsp"></jsp:include>
		<jsp:include page="nav.jsp"></jsp:include>
		<div class="container my-5">
			<h2 class="text-center">Parcel Report</h2>
			<p class="m-1">
			Date Range:
			<% out.print(ft.format(lastMonth)); %>
			<b>-</b>
			<% out.print(ft.format(now)); %>
			</p>
			<table class="w-100 table table-striped table-sm text-center">
				<thead>
					<tr>
						<th>Date</th>
						<th>Parcel ID</th>
						<th>Charge (RM)</th>
						<th>Cumulative charge (RM)</th>
					</tr>
				</thead>
				<c:set var="cumulativeCharge" value="${0 }"></c:set>
				<c:forEach items="${parcels }" var="p">
				<c:set var="cumulativeCharge" value="${cumulativeCharge + p.charge }"></c:set>
				<tr>
					<td>${p.arrivalDate } ${p.arrivalTime }</td>
					<td>${p.id }</td>
					<td>${p.charge }</td>
					<td>${cumulativeCharge }</td>
				</tr>
				</c:forEach>
			</table>
		</div>
	</body>
</html>
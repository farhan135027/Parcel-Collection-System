<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
	<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>UiTM Parcel Collection System</title>
		<link href="bootstrap/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
		<style type="text/css">
		.form-signin {
			max-width: 330px;
			padding: 15px;
		}
		
		.form-signin input[type="email"], #name {
			margin-bottom: -1px;
			border-bottom-right-radius: 0;
			border-bottom-left-radius: 0;
		}
		
		.form-signin input[type="password"] {
			margin-bottom: 10px;
			border-top-left-radius: 0;
			border-top-right-radius: 0;
		}
		
		#staffId, #studentId, #phoneNumber, #address, #email {
			margin-bottom: -1px;
			border-bottom-right-radius: 0;
			border-bottom-left-radius: 0;
			border-top-left-radius: 0;
			border-top-right-radius: 0;
		}
		</style>
		<script type="text/javascript" src="bootstrap/js/bootstrap.min.js"></script>
		<script type="text/javascript">
		function updateRegisterForm() {
			var role = document.getElementById("role").value;
			var input = document.getElementById("input");
			
			if(role == "staff") {
				input.innerHTML = '<div class="form-floating"><input type="number" name="staffId" class="form-control" id="staffId" required><label for="staffId">Staff ID</label></div>';
			} else if(role == "student") {
				input.innerHTML = '<div class="form-floating"><input type="number" name="studentId" class="form-control" id="studentId" required><label for="studentId">Student ID</label></div><div class="form-floating"><input type="text" name="phoneNumber" class="form-control" id="phoneNumber" required><label for="phoneNumber">Phone Number</label></div><div class="form-floating"><input type="text" name="address" class="form-control" id="address" required><label for="address">Address</label></div>';
			}
		}
		</script>
	</head>
	<body>
		<jsp:include page="brand.jsp"></jsp:include>
  		<jsp:include page="nav.jsp"></jsp:include>
		<div class="container text-center">
		  	<main class="form-signin w-100 m-auto">
			  	<form action="RegisterController" method="post">
			    	<img class="mb-4" src="img/uitm-universiti-teknologi-mara-logo.png" alt="" width="72" height="72">
			    	<h2 class="h3 mb-3 fw-normal">Register</h2>
			    	<p>Already registered? <a href="index.jsp">Login</a> now!</p>
			    	<jsp:include page="alert.jsp"></jsp:include>
			    	<div class="w-100 mb-2">
		              	<select class="form-select" name="role" id="role" required onchange="updateRegisterForm()">
		                	<option value="staff">Staff</option>
		                	<option value="student">Student</option>
		              	</select>
		            </div>
		            <div class="form-floating">
				      	<input type="text" name="name" class="form-control" id="name" required>
				      	<label for="name">Name</label>
			    	</div>
			    	<span id="input">
				    	<div class="form-floating">
					      	<input type="number" name="staffId" class="form-control" id="staffId" required>
					      	<label for="staffId">Staff ID</label>
				    	</div>
			    	</span>
			    	<div class="form-floating">
				      	<input type="email" name="email" class="form-control" id="email" required>
				      	<label for="email">Email</label>
			    	</div>
			    	<div class="form-floating">
				      	<input type="password" name="password" class="form-control" id="password" required>
				      	<label for="password">Password</label>
			    	</div>
			    	<button class="w-100 btn btn-lg btn-primary" type="submit">Register</button>
		  		</form>
			</main>
	  	</div>
	</body>
</html>
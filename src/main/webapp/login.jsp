<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="login.css">
<script>
function validate()
{
	
	let email=document.forms["loginForm"]["email"].value;
	let pass=document.forms["loginForm"]["pass"].value;
	 let emailError = document.getElementById("emailError");
	    let passError  = document.getElementById("passError");

	    emailError.innerText = "";
	    passError.innerText = "";
	    let emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

	    if (email === "") {
	        emailError.innerText = "Email is required";
	        return false;
	    }
	    else if (!emailPattern.test(email)) {
	        emailError.innerText = "Enter a valid email address";
	        return false;
	    }

	    if (pass === "") {
	        passError.innerText = "Password is required";
	        return false;
	    }
	    

	    return true;
}

</script>
<script>
function clearError(errorId) {
    document.getElementById(errorId).innerText = "";
}
</script>
<script>
setTimeout(() => {
    let toast = document.getElementById("toast");
    if (toast) {
        toast.remove();
    }
}, 3500);
</script>


</head>
<body>
<%@ include file="/header.jspf" %>
<div id="option">
<h1>Welcome to the Employee Register</h1>
<h2>A space to maintain employee records efficiently</h2>
</div>
<div id="login">
	<h3>Login</h3>
	<br>
	<form name="loginForm" action="EmployeeServlet" method="post" onsubmit="return validate()">
	
	<input type="hidden" name="action" value="login"/>
	<div id="placehold1">
	<h6>Email</h6>
	<input type="text" id="email" name="email" placeholder="Enter Email" onfocus="clearError('emailError')" oninput="clearError('emailError')"></input>
	<span class="error" id="emailError"></span>
	</div>
	<br>
	<div id="placehold1">
	<h6>Password</h6>
	<input type="password" id="pass" name="pass" placeholder="Enter Password" onfocus="clearError('passError')" oninput="clearError('passError')"></input>
	<span class="error" id="passError"></span>
	</div>
	<input type="submit" id="but" value="Submit" >
	</form>
	<%
String loginError = (String) request.getAttribute("loginError");
if (loginError != null) {
%>
    <div id="toast"><%= loginError %></div>
<%
}
%>
	<br>
	
	<h5> Don't have a account? <a href="${pageContext.request.contextPath}/EmployeeServlet?action=signupPage">SignUp</a></h5>
</div>
<%@ include file="/footer.jspf" %>
</body>
</html>
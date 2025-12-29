<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignUp</title>
<link rel="stylesheet" href="signup.css">
<script>
function validate()
{
	let name=document.forms["signupForm"]["name"].value;
	let mail=document.forms["signupForm"]["email"].value;
	let pass=document.forms["signupForm"]["pass"].value;
	let mobile=document.forms["signupForm"]["mobile"].value;
	if(name=="")
	{
		alert("The name is empty, Please enter valid input");
		return false;
	}
	else if(mail=="")
	{
		alert("The email id is empty, Please enter valid input");
		return false;
	}
	else if(pass=="")
	{
		alert("The password is empty, Please enter valid input");
		return false;
	}
	else if(mobile=="")
	{
		alert("The mobile is empty, Please enter valid input");
		return false;
	}
	return true;
}
</script>
</head>

<body>
<%@ include file="/header.jspf" %>
<%
String signupWait = (String) request.getAttribute("signupWait");
if (signupWait != null) {
%>
    <div id="toast"><%= signupWait %></div>
<%
}
%>
<div id=signup>
	<h3>SignUp</h3>
	<form name="signupForm" action="EmployeeServlet" method="post" onsubmit="return validate()">
	<input type="hidden" name="action" value="signup"/>
	<div id="placeholder">
	<h6>Name</h6>
	<input type="text" id="name" name="name" placeholder="Enter Name"></input></div>
	<div id="placeholder">
	<h6>Email</h6>
	<input type="text" id="email" name="email" placeholder="Enter Email"></input></div>
	<div id="placeholder">
	<h6>Password</h6>
	<input type="password" id="pass" name="pass" placeholder="Enter Password"></input></div>
	<div id="placeholder">
	<h6>Mobile</h6>
	<input type="text" id="mobile" name="mobile" placeholder="Enter Mobile"></input></div>
	
	<h4>Profile Image:</h4><input type="hidden" role="uploadcare-uploader"  id="my_image" name="my_image"  data-effects="crop,rotate,enhance,sharp,grayscale" data-button-text="Upload Image"/><br>
	
	<input type="submit" id="but" value="Submit">
	</form>
	
</div>


<script src="//ucarecdn.com/libs/widget/3.x/uploadcare.full.js"></script>
<script src="//ucarecdn.com/libs/widget-tab-effects/1.x/uploadcare.tab-effects.js"></script>
<script>
UPLOADCARE_PUBLIC_KEY = '807faf9782e2846f1cd6'
uploadcare.registerTab('preview', uploadcareEffectsTab)


</script>
<script>
window.onload = function () {
    setTimeout(() => {
        const toast = document.getElementById("toast");
        if (toast) {
            toast.remove();
        }
    }, 3500);
};
</script>


<%@ include file="/footer.jspf" %>
</body>
</html>
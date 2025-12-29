<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add New Employee</title>
<link rel="stylesheet" href="signup.css">
<script>
function validate()
{
	let name=document.forms["addNewEmp"]["name"].value;
	let mail=document.forms["addNewEmp"]["email"].value;
	
	let mobile=document.forms["addNewEmp"]["mobile"].value;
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
<%@ include file="/sidebar3.jspf" %>
<div id=signup>
	<h3>Add New Employee</h3>
	<form name="addNewEmp" action="EmployeeServlet" method="post" onsubmit="return validate()">
	<input type="hidden" name="action" value="addNewEmp"/>
	<div id="placeholder">
	<h6>Name</h6>
	<input type="text" id="name" name="name" placeholder="Enter Name"></input></div>
	<div id="placeholder">
	<h6>Email</h6>
	<input type="text" id="email" name="email" placeholder="Enter Email"></input></div>
	<div id="placeholder">
	
	<h6>Mobile</h6>
	<input type="text" id="mobile" name="mobile" placeholder="Enter Mobile"></input></div>
	
	
	<input type="submit" id="but" value="Submit">
	</form>
</div>
<script src="//ucarecdn.com/libs/widget/3.x/uploadcare.full.js"></script>
<script src="//ucarecdn.com/libs/widget-tab-effects/1.x/uploadcare.tab-effects.js"></script>
<script>
UPLOADCARE_PUBLIC_KEY = '807faf9782e2846f1cd6'
uploadcare.registerTab('preview', uploadcareEffectsTab)


</script>

</body>
</html>
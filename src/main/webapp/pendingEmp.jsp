<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
     <%@ page import="java.util.Map" %>
      
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Pending Employee List</title>
<link rel="stylesheet" href="pendingEmp.css">
</head>
<body>
<%@ include file="/sidebar3.jspf" %>

<%
List<Map<String,Object>> list=
    (List<Map<String,Object>>)request.getAttribute("employeeUnapproved");
if(list!=null){
%>


<div class="employee-container">

	<form action="EmployeeServlet" method="post">
    <input type="hidden" name="action" value="approveBulk">

   
    <div class="employee-row header">
        <div><input type="checkbox" onclick="toggleAll(this)"></div>
        <div>Action</div>
        <div>ID</div>
        <div>Name</div>
        <div>Email</div>
        <div>Department</div>
        <div>Role</div>
    </div>

<%
for (Map<String,Object> emp : list) {
%>

    <div class="employee-row">

        <div>
            <input type="checkbox"
                   name="empIds"
                   value="<%= emp.get("EMPLOYEE_ID") %>">
        </div>

        <div>
            <button type="submit"
                    class="approve-row-btn"
                    name="empId"
                    value="<%= emp.get("EMPLOYEE_ID") %>"
                    >
                Approve
            </button>
        </div>

        <div><%= emp.get("EMPLOYEE_ID") %></div>
        <div><%= emp.get("NAME") %></div>
        <div><%= emp.get("EMAIL") %></div>
        <div><%= emp.get("DEPARTMENT") %></div>
        <div><%= emp.get("ROLE") %></div>

    </div>

<%
}}
%>

    

    
        <button type="submit" class="approve-selected-btn">
            Approve Selected
        </button>
    

</form>
	


</div>

<%@ include file="/footer.jspf" %>
<script>
function toggleAll(source) {
    let checkboxes = document.getElementsByName("empIds");
    for (let i = 0; i < checkboxes.length; i++) {
        checkboxes[i].checked = source.checked;
    }
}
function addEmpId(id) {
    document.getElementById("singleEmpId").value = id;
}
</script>

</body>
</html>
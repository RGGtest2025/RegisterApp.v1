<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="welcome.css">
</head>
<body>

<%
    String user = (String) session.getAttribute("currentAdmin");
%>
<%@ include file="/sidebar3.jspf" %>
<div class="dashboard">

    <div class="header">
        <h1>Welcome, <%= user %></h1>
        <p>Admin Control Panel</p>
    </div>

    <div class="card-grid">

        <form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="pendingEmp">
            <button type="submit">Approve Employee</button>
        </form>

 	<form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="roledepartment">
            <button type="submit">Allocate Role and Department</button>
        </form>
        

        <form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="addEmployee">
            <button type="submit">Add Employee</button>
        </form>

        <form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="removeEmployee">
            <button type="submit">Remove Employee</button>
        </form>
        
        <form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="postAnnouncement">
            <button type="submit">Post Announcement</button>
        </form>

        <form action="EmployeeServlet" method="get" class="card">
            <input type="hidden" name="action" value="chatEmployee">
            <button type="submit">Chat with Employee</button>
        </form>

    </div>

</div>

</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ include file="/sidebar3.jspf" %>

<form action="EmployeeServlet" name="newMsg" method="post">
<input type="hidden" name="action" value="newMsg">
<input type="text" name="message">
<button>Send announcement</button>
</form>
</body>
</html>
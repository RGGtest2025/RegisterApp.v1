<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List" import="java.util.Map"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Announcements</title>
<link rel="stylesheet" href="dispMsg.css">
</head>
<body>
<%@ include file="/sidebar3.jspf" %>


<h1>Announcements</h1>
<div id="messageContainer">

<%Map<String, List<String>> msgs=(Map<String, List<String>>)request.getAttribute("msgList"); 

for(String msgr:msgs.keySet())
	{
	List<String> msgList=msgs.get(msgr);
	for(int i=0;i<msgList.size();i++)
	{
	%>
		<h4> <%=msgr %>:</h4>
		<h6><%=msgList.get(i) %></h6>
	<%}
}
%>
</div>
<div id="messagePost">
<form action="EmployeeServlet" name="newMsg" method="post">
<input type="hidden" name="action" value="newMsg">
<input type="text" name="message">


<button>
    Send announcement
</button>
</form>
</div>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import="java.util.List" %>
     <%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dependent Details</title>
<link rel="stylesheet" href="dependent.css">
</head>
<body>
<%@ include file="/header.jspf" %>
<%
Map<Long, List<Map<String,Object>>> list=
    (Map<Long, List<Map<String,Object>>>)request.getAttribute("dependentDetail");

for (Long emp : list.keySet()) {

    List<Map<String,Object>> dependList = list.get(emp);

    for (Map<String,Object> dependDetails : dependList) {
        for (String depend : dependDetails.keySet()) {
%>
            <b><%= depend %></b> : <%= dependDetails.get(depend) %>
<%
        }
    }
}
%>



<%@ include file="/footer.jspf" %>
</body>
</html>
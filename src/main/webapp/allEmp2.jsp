<%-- <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | Employees</title>
<link rel="stylesheet" href="allEmp.css">
</head>
<body>
<%@ include file="/sidebar.jspf" %>
<% int value=6; %>
<div id="parentContainer">

	
</div>
	<script>
	
	function generateDivs() {
	    const numDivs = <%= value %>; // any number
	    const container = document.getElementById("parentContainer");
	    container.innerHTML = "";

	    for (let i = 1; i <= numDivs; i++) {
	        const div = document.createElement("div");
	        div.className = "dynamicDiv";
	        div.innerText = `This is div number ${i}`;
	        container.appendChild(div);
	    }
	}

	window.onload = generateDivs;
	

</script>
	
</body>
</html> --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | Employees</title>
<link rel="stylesheet" href="allEmp.css">
</head>
<body>

<%@ include file="/sidebar3.jspf" %>

<div id="btn">

    <label for="sort" style="color:white; margin-right:8px;">Sort by:</label>
    <select id="sort" onchange="sortEmployees()">
        <option value="">Select</option>
        <option value="Id">Employee ID</option>
        <option value="Name">Name</option>
    </select>
     <label for="sort" style="color:white; margin-right:8px;">Order:</label>
    <select id="order" onchange="sortEmployees()">
        <option value="">Select</option>
        <option value="Asc">Ascending</option>
        <option value="Desc">Descending</option>
    </select>
    <label for="sort" style="color:white; margin-right:8px;">Department:</label>
    <select id="dep" onchange="sortEmployees()">
    <option value="">Select</option>
    <option value=0>All</option>

    <%
        Map<Long,String> deps =
                (Map<Long,String>) request.getAttribute("departmentList");

        if (deps != null) {
            for (Long d : deps.keySet()) {
    %>
        <option value=<%= d %>>
            <%= deps.get(d) %>
        </option>
    <%
            }
        }
    %>
</select>

</div>


<div id="parentContainer">

<%
	List<Map<String,Object>> list = (List<Map<String,Object>>) request.getAttribute("employeesList");

    if (list!=null) {
    	for(int i=0;i<list.size();i++)
		{
    		if(list.get(i).get("EMPLOYEE_ID")!=null){
%>

    <div class="card">
        <div class="profile">
            <img src="<%= list.get(i).get("IMAGE_LINK") %>" alt="Employee Photo">
        </div>

        

        
			<div class="row">
           
            <span><%= list.get(i).get("EMPLOYEE_ID") %>&nbsp;&nbsp;<b>-&nbsp;&nbsp;<%= list.get(i).get("NAME") %></b></span>
        </div>
        <div class="row">
           
            <span><%= list.get(i).get("EMAIL") %></span>
        </div>

<div class="row">
            
            <span><%= list.get(i).get("ROLE") %></span>
        </div>
        <div class="row">
            
            <span><%= list.get(i).get("DEPARTMENT") %></span>
        </div>

        

        
    </div>

<%
    		}
        }
    }
%>

</div>
<script>
function sortEmployees() {
	const value=document.getElementById("sort").value;
    const order=document.getElementById("order").value;
    const dep=document.getElementById("dep").value;

    if(dep)
    {
    	window.location.href =
       	 "${pageContext.request.contextPath}/EmployeeServlet"+"?action=sort"+"&by=ID"
             +"&order=Asc"+"&dep="+dep+"&user=admin";
    }
    if (value && order && dep) {
        window.location.href =
        	 "${pageContext.request.contextPath}/EmployeeServlet"+"?action=sort"+"&by="+value
              +"&order="+order+"&dep="+dep+"&user=admin";
    }
}
</script>

</body>
</html>

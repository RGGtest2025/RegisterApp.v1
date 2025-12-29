<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
     <%@ page import="java.util.Map" %>
      
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assign Role and Department</title>
<link rel="stylesheet" href="roleAndDepart.css">
</head>
<body>
<%@ include file="/sidebar3.jspf" %>

<%
List<Map<String,Object>> list=
    (List<Map<String,Object>>)request.getAttribute("employeeWithoutRD");
if(list!=null){
%>

<div class="employee-container">

    <div class="employee-row header">
        <div>ID</div>
        <div>Name</div>
        <div>Email</div>
        <div>Department</div>
        <div>Role</div>
        <div>Action</div>
    </div>

<%
for (Map<String,Object> emp : list) {
%>

    <div class="employee-row">

        <div><%= emp.get("EMPLOYEE_ID") %></div>
        <div><%= emp.get("NAME") %></div>
        <div><%= emp.get("EMAIL") %></div>

        <div>
            <select name="dep">
                <option value="">Select</option>
                <%
                    Map<Long,String> deps =
                        (Map<Long,String>) request.getAttribute("departmentList");
                    if (deps != null) {
                        for (Long d : deps.keySet()) {
                %>
                    <option value="<%= d %>"><%= deps.get(d) %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div>
            <select name="role">
                <option value="">Select</option>
                <%
                    Map<Long,String> roles =
                        (Map<Long,String>) request.getAttribute("roleList");
                    if (roles != null) {
                        for (Long r : roles.keySet()) {
                %>
                    <option value="<%= r %>"><%= roles.get(r) %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div>
            <button type="button"
                    class="approve-row-btn"
                    data-empid="<%= emp.get("EMPLOYEE_ID") %>"
                    onclick="saveRoleDept(this)">
                Save
            </button>
        </div>

    </div>

<%
}}
%>

</div>



<%@ include file="/footer.jspf" %>
<script>

function saveRoleDept(button) {

    const row = button.closest(".employee-row");

    const empId = button.getAttribute("data-empid");
    const dep   = row.querySelector('select[name="dep"]').value;
    const role  = row.querySelector('select[name="role"]').value;

    if (!dep || !role) {
        alert("Please select both Department and Role");
        return;
    }

    fetch("EmployeeServlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: new URLSearchParams({
            action: "roleAndDepart",
            empId: empId,
            dep: dep,
            role: role
        })
    })
    .then(res => res.text())
    .then(response => {
        if (response === "success") {
            button.innerText = "Saved";
            button.disabled = true;
            button.style.background = "#4CAF50";
        } else {
            alert("Failed to save. Try again.");
        }
    })
    .catch(() => {
        alert("Server error");
    });
}
</script>



</body>
</html>
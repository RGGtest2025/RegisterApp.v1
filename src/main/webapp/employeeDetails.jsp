<%-- <!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>
<link rel="stylesheet" href="empDet.css">
</head>
<body>
<div id="detail">
<label>Employee Id:</label> ${employeeDetail.EMPLOYEE_ID} <br>
<label>Name:</label> ${employeeDetail.NAME} <br>
<label>Email:</label> ${employeeDetail.EMAIL} <br>
<label>Department:</label> ${employeeDetail.DEPARTMENT} <br>
<label>Mobile:</label> ${employeeDetail.MOBILE}
<img src="${employeeDetail.IMAGE_LINK} ">
</div>
</body>
</html>
 --%>
 
 
<! DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Details</title>
<link rel="stylesheet" href="empDet.css">
</head>
<body>
	<%@ include file="/sidebar2.jspf" %>
	<%@ page import="java.util.List" %>
     <%@ page import="java.util.Map" %>
     <div class="cards-wrapper">
<div class="card">

  <div class="profile">
    <img src="${employeeDetail.IMAGE_LINK}" alt="Employee Photo">
  </div>

  <h2>${employeeDetail.NAME}</h2>

  <div class="row">
    <label>Employee ID</label>
    <span>${employeeDetail.EMPLOYEE_ID}</span>
  </div>


  <div class="row">
    <label>Email</label>
    <span>${employeeDetail.EMAIL}</span>
  </div>


  <div class="row">
    <label>Department</label>
    <span>${employeeDetail.DEPARTMENT}</span>
  </div>
  
  <div class="row">
    <label>Role</label>
    <span>${employeeDetail.ROLE}</span>
  </div>

  <div class="row">
    <label>Mobile</label>
    <span>${employeeDetail.MOBILE}</span>
  </div>

</div>
<div class="dependent-table-card">
    <div class="dep-header">
        <h2>Dependents</h2>
        <button class="add-btn" onclick="addDependentRow()">+ Add</button>
    </div>

    <table class="dependent-table">
        <thead>
            <tr>
                <th>Name</th>
                <th>Age</th>
                <th>Relationship</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody id="dependentBody">

        <%
        Map<Long, List<Map<String,Object>>> list =
            (Map<Long, List<Map<String,Object>>>) request.getAttribute("dependentDetail");

        if (list != null) {
            for (Long emp : list.keySet()) {
                List<Map<String,Object>> dependList = list.get(emp);

                for (Map<String,Object> depend : dependList) {
        %>
        
        <tr data-dependent-id="<%= depend.get("dependentId") %>"
    data-name="<%= depend.get("dependentName") %>"
    data-age="<%= depend.get("age") %>"
    data-relationship="<%= depend.get("relationship") %>">
        
            <td contenteditable="true" 
    data-original="<%= depend.get("dependentName") %>">
    <%= depend.get("dependentName") %>
</td>

<td contenteditable="true" 
    data-original="<%= depend.get("age") %>">
    <%= depend.get("age") %>
</td>


<td contenteditable="true" 
    data-original="<%= depend.get("relationship") %>">
    <%= depend.get("relationship") %>
</td>

                <td>
                
                
    <button class="save-btn" disabled onclick="saveRow(this)">Save</button>

    <button class="delete-btn" onclick="deleteRow(this)">Delete</button>
</td>

            </tr>
        <%
                }
            }
        }
        %>

        </tbody>
    </table>
</div>

</div>

<script>
function saveRow(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");

    const dependentId = row.dataset.dependentId || "";

    const name = cells[0].innerText.trim();
    const age = cells[1].innerText.trim();
    const relationship = cells[2].innerText.trim();

    if (!name || !age || !relationship) {
        alert("All fields are required");
        return;
    }

    const bodyData =
        "action=saveDependent" +
        "&name=" + encodeURIComponent(name) +
        "&age=" + encodeURIComponent(age) +
        "&relationship=" + encodeURIComponent(relationship) +
        "&depid=" + encodeURIComponent(dependentId);

    console.log(bodyData);

    fetch("${pageContext.request.contextPath}/EmployeeServlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: bodyData
    })
    .then(res => res.text())
    .then(alert)
    .catch(console.error);
}

function newRow(btn) {
    const row = btn.closest("tr");
    const cells = row.querySelectorAll("td");

    

    const name = cells[0].innerText.trim();
    const age = cells[1].innerText.trim();
    const relationship = cells[2].innerText.trim();

    if (!name || !age || !relationship) {
        alert("All fields are required");
        return;
    }

    const bodyData =
        "action=newDependent" +
        "&name=" + encodeURIComponent(name) +
        "&age=" + encodeURIComponent(age) +
        "&relationship=" + encodeURIComponent(relationship);
        

    console.log(bodyData);

    fetch("${pageContext.request.contextPath}/EmployeeServlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: bodyData
    })
    .then(res => res.text())
    .then(alert)
    .catch(console.error);
}

function addDependentRow() {
    const tbody = document.getElementById("dependentBody");

    const row = document.createElement("tr");
    row.innerHTML = `
        <td contenteditable="true">Enter Name</td>
        <td contenteditable="true">Age</td>
        <td contenteditable="true">Relationship</td>
        <td>
        <button class="save-btn" disabled onclick="newRow(this)">Save</button>
            <button class="delete-btn" onclick="removeTempRow(this)"> Delete</button>
        </td>
    `;

    tbody.appendChild(row);
}
function deleteRow(btn) {
    if (!confirm("Are you sure you want to remove this dependent?")) return;

    const row = btn.closest("tr");
    const dependentId = row.dataset.dependentId;

    if (!dependentId) {
        row.remove();
        return;
    }

    fetch("${pageContext.request.contextPath}/EmployeeServlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "action=deleteDependent&depid=" + encodeURIComponent(dependentId)
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        row.remove();
    })
    .catch(console.error);
}
function removeTempRow(btn) {
    btn.closest("tr").remove();
}

</script>

<script>
const PLACEHOLDERS = ["Enter Name", "Age", "Relationship"];

function checkRowChange(row) {
    const cells = row.querySelectorAll("td");
    const saveBtn = row.querySelector(".save-btn");

    const name = cells[0].innerText.trim();
    const age = cells[1].innerText.trim();
    const relationship = cells[2].innerText.trim();

    // 1. Block placeholders / empty
    if (
        !name || !age || !relationship ||
        PLACEHOLDERS.includes(name) ||
        PLACEHOLDERS.includes(age) ||
        PLACEHOLDERS.includes(relationship)
    ) {
        saveBtn.disabled = true;
        return;
    }

    // 2. Check changes vs original
    const originalName = row.dataset.name || "";
    const originalAge = row.dataset.age || "";
    const originalRelationship = row.dataset.relationship || "";

    const changed =
        name !== originalName ||
        age !== originalAge ||
        relationship !== originalRelationship;

    saveBtn.disabled = !changed;
}

// Listen for edits
document.addEventListener("input", function (e) {
    const cell = e.target.closest("td[contenteditable]");
    if (!cell) return;

    const row = cell.closest("tr");
    checkRowChange(row);
});
</script>
<script>
document.addEventListener("input", function (e) {
    if (!e.target.matches("td[contenteditable='true']")) return;

    const row = e.target.closest("tr");
    const cells = row.querySelectorAll("td[contenteditable='true']");
    const saveBtn = row.querySelector(".save-btn");

    let changed = false;

    cells.forEach(cell => {
        const original = cell.dataset.original?.trim();
        const current = cell.innerText.trim();

        // ignore placeholders
        if (
            current === "" ||
            current === "Enter Name" ||
            current === "Age" ||
            current === "Relationship"
        ) return;

        if (current !== original) {
            changed = true;
        }
    });

    saveBtn.disabled = !changed;
});
</script>


</body>
</html>


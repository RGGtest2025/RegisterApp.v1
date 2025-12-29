package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



import exception.HandleException;

public class GeneralDAO {
	
	private DatabaseConnection dbCon=new DatabaseConnection();
	//1. Create table
	public void createTable() throws SQLException
	{
		String createQuery = "CREATE TABLE IF NOT EXISTS EMPLOYEE_TABLE ("
	            + "EMPLOYEE_ID BIGINT PRIMARY KEY AUTO_INCREMENT, "
	            + "NAME VARCHAR(50), "
	            + "MOBILE BIGINT, "
	            + "EMAIL VARCHAR(100), "
	            + "DEPARTMENT VARCHAR(100)"
	            + ")";

		Connection con=dbCon.getConnection();
		try(con;Statement stmt=con.createStatement()){
			stmt.executeUpdate(createQuery);
		}
	}
	
	//2. Add Records
	public void addRecords(String name,String email,String pass,long mobile,String image) throws SQLException, HandleException
	{
		String insertQuery;
		if(image!="") {
		insertQuery="Insert into EMPLOYEE_TABLE"
				+ "(name,email,password,mobile,imageLink) values (?,?,?,?,?)";
		}
		else
		{
			insertQuery="Insert into EMPLOYEE_TABLE"
					+ "(name,email,password,mobile) values (?,?,?,?)";
		}
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(insertQuery))
		{
			psmt.setString(1, name);
			psmt.setString(2,email);
			psmt.setString(3, pass);
			psmt.setLong(4,mobile);
			if(image!="") {
			psmt.setString(5, image);
			}
			psmt.executeUpdate();
		}
		catch(SQLIntegrityConstraintViolationException e)
		{
			throw new HandleException("The email already exists!");
		}
	}
	
	
	
	//3. Retrieve Info
	public List<Map<String,Object>> retrieveInfo(String name) throws SQLException, HandleException
	{
		String getQuery="select * from employee_table e inner join department d on e.department=d.dep_id where LOWER(e.name)=?";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getQuery))
		{
			psmt.setString(1, name.toLowerCase());
			return processDBResult(psmt,false);
		}
	}
	
	public List<Map<String,Object>> retrieveInfoWithEmail(String email) throws SQLException, HandleException
	{
		String getQuery="select * from employee_table e inner join department d on e.department=d.dep_id where LOWER(e.email)=?";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getQuery))
		{
			psmt.setString(1, email.toLowerCase());
			return processDBResult(psmt,false);
		}
	}
	
	public List<Map<String,Object>> retrieveUnApprovedEmp() throws SQLException, HandleException
	{
		String getQuery="select * from employee_table e inner join department d on e.department=d.dep_id where e.approved=false";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getQuery))
		{
			return processDBResult(psmt,false);
		}
	}
	
	
	
	public Map<String,Object> checkEmployee(String email,String password) throws SQLException, HandleException
	{
		
		String getQuery="select * from employee_table e inner join department d on e.department=d.dep_id where e.email=? and e.password=?";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getQuery))
		{
			psmt.setString(1, email);
			psmt.setString(2,password);
			
			List<Map<String,Object>> res=(processDBResult(psmt,false));
			if(res.size()==1)
			{
				
				return res.get(0);
			}
			else
			{
				return null;
			}
		}
	}
	
	//4. Modify Info
	public <T> void modifyInfo(String employee,T value,String index) throws HandleException, SQLException
	{
		
		String modifyQuery="Update EMPLOYEE_TABLE set "+index+"=? where LOWER(name)=?";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(modifyQuery))
		{
			psmt.setObject(1, value);
			psmt.setString(2, employee.toLowerCase());
			psmt.executeUpdate();
		}
	}
	
	//5,6. Print Record
	public List<Map<String,Object>> printRecord(long num,String index,String order,long depart) throws SQLException, HandleException
	{
		String printQuery;
		if(depart==0) {
			printQuery="select * from employee_table e inner join department d on e.department=d.dep_id ORDER BY "+index+" "+order+" LIMIT ?";
		}
		else {
			printQuery="select * from employee_table e inner join department d on e.department=d.dep_id where e.department=? order by e."+index+" "+order+" limit ?";
		}
		
	    Connection con=dbCon.getConnection(); 
	    try(con;PreparedStatement psmt=con.prepareStatement(printQuery))
	    {
	    	if(depart==0) {
	    		psmt.setLong(1, num);
	    	}
	    	else {
			psmt.setLong(1, depart);
			psmt.setLong(2, num);
	    	}
			return processDBResult(psmt,true);
	    }
	}
	
	//7. Delete Record
	public void deleteRecord(long id) throws SQLException
	{
		String deleteQuery="Delete from EMPLOYEE_TABLE where employee_id=?";
		
		
	    Connection con=dbCon.getConnection(); 
	    try(con;PreparedStatement psmt=con.prepareStatement(deleteQuery))
	    {
			psmt.setLong(1, id);
			psmt.executeUpdate();
	        
	    }
	}
	
	//Return values to display
	public List<Map<String,Object>> processDBResult(PreparedStatement psmt,boolean multiple) throws SQLException, HandleException
	{
		List<Map<String,Object>> result=new ArrayList<>();
		
		try (ResultSet resSet=psmt.executeQuery()) {
			Map<String,Object>singleEmp=new HashMap<>();
			
			while(resSet.next()) {
        		singleEmp.put("EMPLOYEE_ID",resSet.getLong("EMPLOYEE_ID"));
        		singleEmp.put("NAME",resSet.getString("NAME"));
        		singleEmp.put("MOBILE",resSet.getLong("MOBILE"));
        		singleEmp.put("EMAIL",resSet.getString("EMAIL"));
        		singleEmp.put("DEPARTMENT",resSet.getString("DEP_NAME"));
        		singleEmp.put("IMAGE_LINK", resSet.getString("IMAGELINK"));
        		singleEmp.put("ROLE", resSet.getString("ROLE"));
        		result.add(singleEmp);
        		singleEmp=new HashMap<>();
			}
			if(multiple) {
			result.add(singleEmp);
			}
		}
		
		return result;
	}

	public boolean isApproved(String email) throws SQLException {
		String checkApproval="Select approved from employee_table where email=?";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(checkApproval))
		{
			psmt.setString(1, email);
			ResultSet rs=psmt.executeQuery();
			if(rs.next())
			{
				return rs.getBoolean("approved");
			}
		}
		return false;
	}

	public Map<String,Object> checkAdmin(String email, String password) throws SQLException, HandleException {
		String getQuery="SELECT * FROM EMPLOYEE_TABLE e INNER JOIN admin a ON a.employee_id = e.employee_id INNER JOIN department d ON e.department = d.dep_id WHERE e.email = ?  AND e.password = ?;";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getQuery))
		{
			psmt.setString(1, email);
			psmt.setString(2,password);
			
			List<Map<String,Object>> res=(processDBResult(psmt,false));
			if(res.size()==1)
			{
				
				return res.get(0);
			}
			else
			{
				return null;
			}
		}
			
	}

	public void approveUser(String empId) throws SQLException {
		long emp=Long.parseLong(empId);
		String approveQuery="update employee_table set approved=true where employee_id=?";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(approveQuery))
		{
			psmt.setLong(1, emp);
			psmt.executeUpdate();
		}
		
	}

	public Map<Long,String> getDepartments() throws SQLException {
		String approveQuery="select * from department";
		Map<Long,String>depart=new HashMap<>();
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(approveQuery)){
		try (ResultSet resSet=psmt.executeQuery()) {
	
			while(resSet.next()) {
				if(resSet.getLong("dep_id")!=1) {
				depart.put(resSet.getLong("dep_id"),resSet.getString("dep_name"));
				}
			}
			
		}
		}
		
		return depart;
	}

	public void deleteUser(String empId) throws SQLException {
		long emp=Long.parseLong(empId);
		String approveQuery="delete from employee_table where employee_id=?";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(approveQuery))
		{
			psmt.setLong(1, emp);
			psmt.execute();
		}
		
	}

	public List<Map<String, Object>> retrieveNoRDEmp() throws SQLException {
		String noRDEmp="Select * from employee_table where department=1";
		Connection con=dbCon.getConnection();
		List<Map<String,Object>> result=new ArrayList<>();
		try(con;PreparedStatement psmt=con.prepareStatement(noRDEmp)){
			
			try (ResultSet resSet=psmt.executeQuery()) {
				Map<String,Object>singleEmp=new HashMap<>();
				while(resSet.next()) {
	        		singleEmp.put("EMPLOYEE_ID",resSet.getLong("EMPLOYEE_ID"));
	        		singleEmp.put("NAME",resSet.getString("NAME"));
	        		singleEmp.put("EMAIL",resSet.getString("EMAIL"));
	        		result.add(singleEmp);
	        		singleEmp=new HashMap<>();
				}
				
			}
		}
		return result;
	}

	public Map<Long, String> getRoles() throws SQLException {
		String roleQuery="select * from role";
		Map<Long,String>depart=new HashMap<>();
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(roleQuery)){
		try (ResultSet resSet=psmt.executeQuery()) {
	
			while(resSet.next()) {
				depart.put(resSet.getLong("role_id"),resSet.getString("role_name"));
			}
			
		}
		}
		
		return depart;
	}

	public boolean assignRD(String empId, String dep, String rol) throws SQLException {
		long emp=Long.parseLong(empId);
		long depId=Long.parseLong(dep);
		long roleId=Long.parseLong(rol);
		
		String role="Yet to be assigned";
		
		String roleQuery="Select * from role where role_id="+roleId+";";	
		String changeQuery="update employee_table set department=?, role=? where employee_id=?;";
		
		Connection con2=dbCon.getConnection();
		try(con2;PreparedStatement psmt2=con2.prepareStatement(roleQuery)){
			try (ResultSet resSet2=psmt2.executeQuery()) {
				while(resSet2.next()) {
					role=resSet2.getString("role_name");
				}			
			}
		}
		Connection con3=dbCon.getConnection();
		try(con3;PreparedStatement psmt3=con3.prepareStatement(changeQuery)){
			psmt3.setLong(1, depId);
			psmt3.setString(2, role);
			psmt3.setLong(3, emp);
			psmt3.executeUpdate();
		}
		return true;
	}

	public Map<String, List<String>> getMessages() throws SQLException {
		Map<String, List<String>> result=new HashMap<>();
		String msgQuery="select m.admin_id,m.message,e.name from messages m inner join admin a on m.admin_id=a.admin_id inner join employee_table e on e.employee_id=a.employee_id;";
		List<String> msgs=new ArrayList<>();
		String msgrName="";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(msgQuery)){
		try (ResultSet resSet=psmt.executeQuery()) {
	
			while(resSet.next()) {
				msgrName=resSet.getString("name");
				msgs.add(resSet.getString("message"));
			}
			result.put(msgrName, msgs);
			
		}
	}
		return result;
	}

	public long getAdminId(String email) throws SQLException {
		String admin="select a.admin_id from admin a inner join employee_table e on e.employee_id=a.employee_id where e.email=?";
		long adminId=0;
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(admin)){
			psmt.setString(1, email);
		try (ResultSet resSet=psmt.executeQuery()) {
	
			while(resSet.next()) {
				adminId=resSet.getLong("admin_id");
			}
		}
		}
		
		return adminId;
	}

	public void putMsg(long adminId, String msg) throws SQLException {
		String putMsg="insert into messages(admin_id,message) values(?,?);";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(putMsg)){
			psmt.setLong(1, adminId);
			psmt.setString(2, msg);
			psmt.execute();
		}
		
	}
	
}

//
//public void addRecords(Employee emp) throws SQLException, HandleException
//{
//	String insertQuery;
//	if(emp.getImage()!="") {
//	insertQuery="Insert into EMPLOYEE_TABLE"
//			+ "(name,email,password,mobile,imageLink) values (?,?,?,?,?)";
//	}
//	else
//	{
//		insertQuery="Insert into EMPLOYEE_TABLE"
//				+ "(name,email,password,mobile) values (?,?,?,?)";
//	}
//	
//	Connection con=dbCon.getConnection();
//	try(con;PreparedStatement psmt=con.prepareStatement(insertQuery))
//	{
//		psmt.setString(1, emp.getName());
//		psmt.setString(2,emp.getEmail());
//		psmt.setString(3, emp.getPass());
//		psmt.setLong(4,emp.getMobile());
//		if(emp.getImage()!="") {
//		psmt.setString(5, emp.getImage());
//		}
//		psmt.executeUpdate();
//	}
//	catch(SQLIntegrityConstraintViolationException e)
//	{
//		throw new HandleException("The email already exists!");
//	}
//}


package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;




public class DependentDAO {
	private DatabaseConnection dbCon=new DatabaseConnection();
	private static Map<Long,String> empName=new HashMap<>();

	//9. Create Dependent table
	public void createDependTable() throws SQLException
	{
		String dependencyTable="CREATE TABLE IF NOT EXISTS DEPENDENT_TABLE("
		        +"DEPENDENT_ID INT PRIMARY KEY AUTO_INCREMENT,"
		        +"EMPLOYEE_ID BIGINT NOT NULL,"
		        +"AGE INT NOT NULL,"
		        +"RELATIONSHIP VARCHAR(30),"
		        +"FOREIGN KEY(EMPLOYEE_ID) REFERENCES EMPLOYEE_TABLE(EMPLOYEE_ID)"
		        +"ON DELETE CASCADE"
		        +")";

	
	try(Connection con=dbCon.getConnection();Statement stmt=con.createStatement()){
		stmt.executeUpdate(dependencyTable);
	}
	}
	//10. Add dependent
	public void addDependentRecord(long  employee_id,String name,int age,String relation) throws SQLException
	{
		String insertValue="Insert into DEPENDENT_TABLE"
				+ "(employee_id,dependent_name,age,relationship) values (?,?,?,?)";
		
		try(Connection con=dbCon.getConnection();
				PreparedStatement psmt=con.prepareStatement(insertValue))
		{
		psmt.setLong(1, employee_id);
		psmt.setString(2,name);
		psmt.setInt(3, age);
		psmt.setString(4, relation);
		
		psmt.executeUpdate();
		}
	}
	
	//11a. Display particular Dependent with ID
	public<T> Map<Long,List<Map<String,Object>>> displayDependententDetailWithId(long value) throws SQLException
	{
		String insertValue;
		insertValue="select e.employee_id,e.name,d.dependent_id,d.dependent_name,d.age,d.relationship from EMPLOYEE_TABLE e inner join "
				+ "DEPENDENT_TABLE d on e.employee_id=d.employee_id where e.employee_id=?;";
		
		Connection con=dbCon.getConnection();
		
		try(con;PreparedStatement psmt=con.prepareStatement(insertValue)){
			psmt.setObject(1, value);
			return employeeDependentsMapper(psmt);
		}
	}
	
	//11b. Display particular Dependent with ID
	public<T> Map<Long,List<Map<String,Object>>> displayDependententDetailWithName(String value) throws SQLException
	{
		String insertValue;
		insertValue="select e.employee_id,e.name,d.dependent_id,d.dependent_name,d.age,d.relationship from EMPLOYEE_TABLE e inner join "
				+ "DEPENDENT_TABLE d on e.employee_id=d.employee_id where e.name=?;";
		
		Connection con=dbCon.getConnection();
		
		try(con;PreparedStatement psmt=con.prepareStatement(insertValue)){
			psmt.setObject(1, value);
			return employeeDependentsMapper(psmt);
		}
	}
	
	public<T> Map<Long,List<Map<String,Object>>> displayDependententDetailWithEmail(String email) throws SQLException
	{
		String insertValue;
		insertValue="select e.employee_id,e.name,d.dependent_id,d.dependent_name,d.age,d.relationship from EMPLOYEE_TABLE e inner join "
				+ "DEPENDENT_TABLE d on e.employee_id=d.employee_id where e.email=?;";
		
		Connection con=dbCon.getConnection();
		
		try(con;PreparedStatement psmt=con.prepareStatement(insertValue)){
			psmt.setObject(1, email);
			return employeeDependentsMapper(psmt);
		}
	}
	
	//12. Display all dependent
	public Map<Long,List<Map<String,Object>>> listAllDependent(long num)throws SQLException
	{
		
		String print="select e.employee_id,e.name,d.dependent_id,d.dependent_name,d.age,d.relationship from incubationDB.EMPLOYEE_TABLE e "
			+ "inner join incubationDB.DEPENDENT_TABLE d "
			+ "on e.employee_id=d.employee_id order by e.employee_id ASC LIMIT ?";
	
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(print)){
			psmt.setLong(1, num);
			return employeeDependentsMapper(psmt);
		}
	}
	
	//Display Logic
	public Map<Long,List<Map<String,Object>>> employeeDependentsMapper(PreparedStatement psmt) throws SQLException
	{
		Map<Long,List<Map<String,Object>>> employeeAndDepends=new HashMap<>();
		
		try (ResultSet resSet=psmt.executeQuery()){
	
			ResultSetMetaData rstmd=resSet.getMetaData();
		
			Map<String,Object> dependent;
			while(resSet.next())
			{
				long empId=resSet.getLong(rstmd.getColumnName(1));
        		String eName=resSet.getString(rstmd.getColumnName(2));
        		
        		empName.put(empId,eName);
        		;
        		dependent=new HashMap<>();
        		dependent.put("dependentId",resSet.getLong(rstmd.getColumnName(3)));
        		dependent.put("dependentName",resSet.getString(rstmd.getColumnName(4)));
        		dependent.put("age",resSet.getInt(rstmd.getColumnName(5)));
        		dependent.put("relationship",resSet.getString(rstmd.getColumnName(6)));
        		
        		List<Map<String,Object>> dependentList=employeeAndDepends.get(empId);

        		if (dependentList==null) {
        			dependentList=new ArrayList<>();
        		    employeeAndDepends.put(empId,dependentList);
        		}
        		dependentList.add(dependent);
			}
		}
		return employeeAndDepends;
	}
	
	public Map<Long,String> getEmployeeName()
	{
		
		return empName;
	}
	public void modifyDependentRecord(long depid, String name, int age, String relation) throws SQLException {
		//System.out.println("update dependent_table set dependent_name='"+name+"', age="+age+", relationship='"+relation+"' where dependent_id="+depid+";");
		String modify="update dependent_table set dependent_name=?, age=?, relationship=? where dependent_id=?;";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(modify)){
			psmt.setString(1, name);
			psmt.setInt(2, age);
			psmt.setString(3, relation);
			psmt.setLong(4, depid);
			psmt.executeUpdate();
		}
		
	}
	public void deleteDependent(String depId) throws SQLException {
		long dep=Long.parseLong(depId);
		String delete="delete from dependent_table where dependent_id=?";
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(delete)){
			psmt.setLong(1, dep);
			psmt.execute();
		}
		
	}
}
//select e.employee_id,e.name,d.dependent_name,d.age,d.relationship from incubationDB.EMPLOYEE_TABLE e inner join incubationDB.DEPENDENT_TABLE d on e.employee_id=d.employee_id order by e.employee_id ASC LIMIT 12
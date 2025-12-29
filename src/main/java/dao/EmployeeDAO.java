package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Employee;




public class EmployeeDAO {
	private DatabaseConnection dbCon=new DatabaseConnection();

	//8.2
	public void addEmpRecords(Employee emp) throws SQLException
	{
		
		String insertValue="Insert into EMPLOYEE_TABLE"
				+ "(name,mobile,email,department) values (?,?,?,?)";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(insertValue)){
			psmt.setString(1, emp.getName());
			psmt.setLong(2,emp.getMobile());
			psmt.setString(3, emp.getEmail());
			psmt.setString(4, emp.getDepartment());
			
			psmt.executeUpdate();
		}
		
	}
	//8.3
	public List<Employee> retrieveEmpRecords(String name) throws SQLException
	{
		
		List<Employee> result=new ArrayList<>();
		
		String getInfo="Select * from EMPLOYEE_TABLE where LOWER(name)=?";
		
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(getInfo)){
			psmt.setString(1, name.toLowerCase());
		
			return employeeListProcessor(psmt,result);
		}
	}
	
	public List<Employee> employeeListProcessor(PreparedStatement psmt,List<Employee> result) throws SQLException
	{
		try (ResultSet resSet=psmt.executeQuery()) {
			while (resSet.next()) {
				result.add(new Employee(resSet.getLong("EMPLOYEE_ID"),resSet.getString("NAME"),
        				resSet.getLong("MOBILE"),resSet.getString("EMAIL"),resSet.getString("DEPARTMENT")));
			}
		}
		return result;
	}
	//8.5,8.6
	public List<Employee> listNEmpRecords(long num,String index,String order)throws SQLException
	{
		List<Employee> result=new ArrayList<>();
		
		String print="SELECT * FROM EMPLOYEE_TABLE ORDER BY "+index+" "+order+" LIMIT ?";
			
		Connection con=dbCon.getConnection();
		try(con;PreparedStatement psmt=con.prepareStatement(print)){
			psmt.setLong(1, num);
			return employeeListProcessor(psmt,result);
		}
	}
}

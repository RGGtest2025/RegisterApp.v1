package service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import dao.DependentDAO;
import exception.HandleException;
import utility.UtilityChecks;

public class DependentService {
	private final DependentDAO dep=new DependentDAO();

	public void createDependent() throws SQLException
	{
		dep.createDependTable();
	}
	
	public void addDependents(long employee_id,String name,int age,String relation) throws HandleException, SQLException 
	{
		UtilityChecks.nullCheck(name,relation);
		dep.addDependentRecord(employee_id, name, age, relation);
	}
	
	public void modifyDependents(long depid,String name,int age,String relation)throws HandleException, SQLException  {
		UtilityChecks.nullCheck(name,relation);
		dep.modifyDependentRecord(depid, name, age, relation);
	}
	
	public<T> Map<Long,List<Map<String,Object>>> displaySingleEmpDependentsWithId(long value) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(value);
		return dep.displayDependententDetailWithId(value);
	}
	
	public<T> Map<Long,List<Map<String,Object>>> displaySingleEmpDependentsWithName(String value) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(value);
		return dep.displayDependententDetailWithName(value);
	}
	
	public<T> Map<Long,List<Map<String,Object>>> displaySingleEmpDependentsWithEmail(String email) throws HandleException, SQLException
	{
		UtilityChecks.nullCheck(email);
		return dep.displayDependententDetailWithEmail(email);
	}
	
	public Map<Long,List<Map<String,Object>>> displayAllEmpDependents(long num) throws HandleException, SQLException
	{
		
		return dep.listAllDependent(num);
	}
	public Map<Long,String> getEmployeeDetails()
	{
		return dep.getEmployeeName();
	}

	public void deleteDependent(String depId)throws SQLException {
		dep.deleteDependent(depId);
		
	}
}


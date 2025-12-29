package model;

public class Dependent {
		private long dependentId;
		private long employeeId;
		private int age;
		private String relationship;
		private String dependentName;
		
		public long getDepId()
		{
			return dependentId;
		}
		
		public long getEmpId()
		{
			return employeeId;
		}
		
		public int getAge()
		{
			return age;
		}
		
		public String getRelationship() {
			return relationship;
		}
		
		public String getDepName()
		{
			return dependentName;
		}
}

package javaprj.studentmanagement;

public class Employee {
	private long empId;
	private String empName;
	private double empSalary;
	private long empContact;
	private String empEail;
	public Employee(long empId, String empName, double empSalary, long empContact, String empEail) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.empContact = empContact;
		this.empEail = empEail;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", empContact="
				+ empContact + ", empEail=" + empEail + "]";
	}

}

package com.sub.pack;

import java.util.Objects;

public class Employee {

	private String id;
	private String name;
	private double salsry;
    private String dept;
	public Employee(String id, String name, double salsry, String dept) {
		super();
		this.id = id;
		this.name = name;
		this.salsry = salsry;
		this.dept = dept;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalsry() {
		return salsry;
	}
	public void setSalsry(double salsry) {
		this.salsry = salsry;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	@Override
	public int hashCode() {
		return Objects.hash(dept, id, name, salsry);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(dept, other.dept) && Objects.equals(id, other.id) && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salsry) == Double.doubleToLongBits(other.salsry);
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salsry=" + salsry + ", dept=" + dept + "]";
	}
    
    
	

}

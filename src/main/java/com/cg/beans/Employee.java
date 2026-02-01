package com.cg.beans;

public class Employee {
	
	private String name;
	private String role;
	private double salary;
	private long mob_num;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public long getMob_num() {
		return mob_num;
	}
	public void setMob_num(long mob_num) {
		this.mob_num = mob_num;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", role=" + role + ", salary=" + salary + ", mob_num=" + mob_num + "]";
	}
	
	public void  display() {
		System.out.println("Name is:"+name);
		System.out.println("Role is:"+role);
		System.out.println("Salary is:"+salary);
		System.out.println("Mobile number is:"+mob_num);
	}
	
	
	
	

}

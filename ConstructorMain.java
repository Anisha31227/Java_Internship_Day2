package com;
class Employee{
	String name;
	int salary;
	Employee(){
		name = "Unknown";
		salary = 0;
	}
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Salary: " + salary);
	}
}
public class ConstructorMain {
	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.display();
	}
}

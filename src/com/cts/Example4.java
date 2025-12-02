package com.cts;
import java.util.*;

public class Example4 {

	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<Employee>();
		al.add(new Employee(101,"Gaurav"));
		al.add(new Employee(109,"Ravi"));
		al.add(new Employee(107,"Deepak"));
		al.add(new Employee(103,"Rohit"));
		al.add(new Employee(105,"Bobby"));
		System.out.println("...............................");
		Iterator<Employee> it=al.iterator();
		while(it.hasNext())
		{
			Employee e=it.next();
			System.out.println("Employee ID :"+e.getEmpid());
			System.out.println("Employee name :"+e.getEmpname());
			System.out.println("...................................");
		}
		
	}

}

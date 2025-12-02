package com.cts;
import java.util.*;

public class Example5 {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(new Employee(101,"Gaurav"));
		al.add(new Address("505","Supertech"));
		al.add(new Employee(109,"Ravi"));
		al.add(new Address("209","Ashok nagar"));
		al.add(new Employee(107,"Deepak"));
		al.add(new Address("G03","Modern"));
		al.add(new Employee(103,"Rohit"));
		al.add(new Address("UG05","Anil"));
		al.add(new Employee(105,"Bobby"));
		al.add(new Address("205","Mohit"));
		System.out.println("...............................");
		Iterator<Employee> it=al.iterator();
		while(it.hasNext())
		{
			Object o=it.next();
			if(o instanceof Employee)
			{
				Employee e=(Employee)o;
				System.out.println("Employee ID :"+e.getEmpid());
				System.out.println("Employee name :"+e.getEmpname());
				System.out.println("...................................");
			}
			else if(o instanceof Address)
			{
				Address a=(Address)o;
				System.out.println("Flat no. :"+a.getFlat());
				System.out.println("Apartment name :"+a.getApartment());
				System.out.println("..................................");
			}
			
		}
		
	}

}

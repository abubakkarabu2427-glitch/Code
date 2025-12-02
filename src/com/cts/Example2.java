package com.cts;
import java.util.*;

public class Example2 {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add("Hello");
		al.add(3.14);
		al.add('*');
		al.add(true);
		al.add(1001);
		System.out.println(al);
		System.out.println("...............................");
		for(int i=0;i<al.size();i++)
		{
			System.out.println(al.get(i));
		}
		System.out.println("...............................");
		Iterator it=al.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println("...............................");
		for(Object o:al)
		{
			System.out.println(o);
		}

	}

}

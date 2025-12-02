package com.cts;
import java.util.*;

public class Example3 {

	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList<String>();
		al.add("Hello");
		al.add("How");
		al.add("Are");
		al.add("You");
		al.add("bro ?");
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

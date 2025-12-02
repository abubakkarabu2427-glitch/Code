package com.cts;
import java.util.*;

public class Example {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(1002);
		al.add(1007);
		al.add(1009);
		al.add(1005);
		al.add(1003);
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

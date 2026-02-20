package com.test;

import java.util.List;

class Student{
	int studentd;
	String name;
	
	public Student(int studentd, String name) {
		this.studentd = studentd;
		this.name = name;
	}
}

interface Test1{
	public void print(Student s);
}

interface Test{
	public void print(double a, double b);
}

public class Program {

	public static void main(String[] args) {
		List<String> list = List.of("A","B","C");
		String[] array = list.toArray(String[]::new);
		for(String s : array) {
			System.out.println(s);
		}
	}
	
		
	
	public static void main4(String[] args) {
		System.out.println("Hi ".repeat(4));
	}
	
	public static void main3(String[] args) {
		String name = "   ";
		System.out.println(name.isBlank());
	}
	
	public static void main2(String[] args) {
		Test1 t = (var s) -> System.out.println(s.studentd+" "+s.name);
		
		t.print(new Student(1, "Nikhil"));
	}
	
	
	public static void main1(String[] args) {

		System.out.println("Hello World");
		Test t = (var x, var y) -> System.out.println(x+y);
		
		t.print(10,20);
		
	}

}

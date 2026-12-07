package com.oops;

public class Student {
	
	String name;
	int marks;
	
	Student(String n,int m){
		name=n;
		marks=m;
	}

	public static void main(String[] args) {
		
		Student S1=new Student("LOKI",100);
		Student S2=new Student("gopi",100);

		Student S3=new Student("adhi",100);
		
		System.out.println(S1.name +"" +S1.marks);
		System.out.println(S2.name +"" +S2.marks);
		System.out.println(S3.name +"" +S3.marks);



		
		
	}

}

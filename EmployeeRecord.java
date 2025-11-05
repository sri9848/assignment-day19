package com.codegan.assignmentday19;

import java.util.Scanner;

public class EmployeeRecord {
	
	int eid;
	String ename;
	double esalary;
	int eexp;
	double bonus;
	
	//default constructor
	public EmployeeRecord() {
		this(0, "null");
		//System.out.println("default values");
	}
	public EmployeeRecord(int eid,String ename) {
		this(eid,ename,0.0);
		
	}
	public EmployeeRecord(int eid,String ename,double esalary) {
		this(eid,ename,esalary,0);
	}
	public EmployeeRecord(int eid,String ename,double esalary,int eexp) {
		this(eid,ename,esalary,eexp,0.0);
	}
	public EmployeeRecord(int eid,String ename,double esalary,int eexp,double bonus) {
		this.eid=eid;
		this.ename=ename;
		this.esalary=esalary;
		this.eexp=eexp;
		this.bonus=bonus;
		if(eexp<3) {
			this.bonus = esalary*0.05;
		}
		else {
			if(eexp>=3&&eexp<=7) {
				this.bonus = esalary*0.10;
			}
			else {
				if(eexp>7) {
					this.bonus=esalary*0.15;
				}
			}
		}
	}
	void display() {
		System.out.println("ID: "+eid);
		System.out.println("Name: "+ename);
		System.out.println("Salary: "+esalary);
		System.out.println("Experience: "+eexp);
		System.out.println("Bonus: "+bonus);
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int eid=sc.nextInt();
		sc.nextLine();
		String ename=sc.nextLine();
		double esalary=sc.nextDouble();
		int eexp=sc.nextInt();
		double bonus = 0;
		EmployeeRecord er=new EmployeeRecord(eid,ename,esalary,eexp,bonus);
		er.display();

	}

}

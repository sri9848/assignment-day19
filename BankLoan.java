package com.codegan.assignmentday19;

import java.util.Scanner;

public class BankLoan {
	
	int loanid;
	String name;
	int loanamount;
	String loanType;
	double totalpayable;
	double intreset;
	public BankLoan(){
		this(0,"null");
	}
	public BankLoan(int loanid,String name) {
		this(loanid,name,0);
	}
	public BankLoan(int loanid,String name,int loanamount) {
		this(loanid,name,loanamount,"null");
	}
	public BankLoan(int loanid,String name,int loanamount,String loanType) {
		this(loanid,name,loanamount,loanType,0.0); 
	}
	public BankLoan(int loanid,String name,int loanamount,String loanType,double totalpayable) {
		this.loanid=loanid;
		this.name=name;
		this.loanamount=loanamount;
		this.loanType=loanType;
		this.totalpayable=totalpayable;
		if(loanType.equalsIgnoreCase("home")) {
			intreset=loanamount*0.08;
			this.totalpayable=loanamount+intreset;
			
		}else {
			if(loanType.equalsIgnoreCase("car")) {
				intreset=loanamount*0.09;
				this.totalpayable=loanamount+intreset;
			}
			else {
				if(loanType.equalsIgnoreCase("personal")) {
					intreset=loanamount*0.11;
					this.totalpayable=loanamount+intreset;
				}
				else {
					System.out.println("Enter the valid loan Type");
				}
			}
		}
	}
	void display() {
		System.out.println("Loan ID: "+loanid);
		System.out.println("Customer Name: "+name);
		System.out.println("Loan Amount: "+loanamount);
		System.out.println("Loan Type: "+loanType);
		System.out.println("Total Payable: "+totalpayable);
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int loanid=sc.nextInt();
		sc.nextLine();
		String name=sc.nextLine();
		int loanamount=sc.nextInt();
		sc.nextLine();
		String loanType=sc.nextLine();
		double totalpayable=0;
		BankLoan b=new BankLoan(loanid,name,loanamount,loanType,totalpayable);
		b.display();
	}

}

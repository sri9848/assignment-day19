package com.codegan.assignmentday19;

import java.util.Scanner;

public class VehicleMileage {
	String vechileNumber;
	String brand;
	double fuel;
	double distance;
	double mileage;
	public VehicleMileage(){
		this("null","null");
	}
	public VehicleMileage(String vechileNumber,String brand) {
		this(vechileNumber,brand,0.0);
	}
	public VehicleMileage(String vechileNumber,String brand,double fuel) {
		this(vechileNumber,brand,fuel,0.0);
	}
	public VehicleMileage(String vechileNumber,String brand,double fuel,double distance) {
		this(vechileNumber,brand,fuel,distance,0.0);
	}
	public VehicleMileage(String vechileNumber,String brand,double fuel,double distance,double mileage) {
		this.vechileNumber=vechileNumber;
		this.brand=brand;
		this.fuel=fuel;
		this.distance=distance;
		
		mileage=distance/fuel;
		this.mileage=mileage;
	}
	void display() {
		System.out.println("Vehicle No: "+vechileNumber);
		System.out.println("Brand: "+brand);
		System.out.println("Fuel Consumed: "+fuel);
		System.out.println("Distance Travelled: "+distance);
		System.out.println("Mileage: "+mileage+" km/l");
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String vechileNumber=sc.nextLine();
		String brand=sc.nextLine();
		double fuel=sc.nextDouble();
		double distance=sc.nextDouble();
		double mileage=0;
		VehicleMileage v=new  VehicleMileage(vechileNumber, brand,fuel,distance,mileage);
		v.display();
	}

}

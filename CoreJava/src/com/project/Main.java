package com.project;

import java.util.Scanner;


abstract class Shape{
	float area;
	
	abstract void acceptInput();
	abstract void calcArea();
	abstract void display();
}


class Square extends Shape{
	
	private float side;
	
	@Override
	void acceptInput() {
		
		//setting
		System.out.println("Enter the side");
		Scanner scan = new Scanner(System.in);
		side=scan.nextFloat();
		
	}
	
	@Override
	void calcArea() {
		
		area=side * side;
		
	}
	
	// getting
	@Override
	void display() {
		
		System.out.println("The area of square is " + area);
	}
}


class Rectangle extends Shape{
	
	private float length;
	private float breadth;
	
	@Override
	void acceptInput() {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the length of rectangle");
		length=scan.nextFloat();
		System.out.println("Enter the length of rectangle");
		breadth=scan.nextFloat();
		
	}
	
	@Override
	void calcArea() {

		area=length * breadth;
	}
	
	@Override
	void display() {

		System.out.println("The area of rectangle is " + area);
	}
}

class Circle extends Shape{
	
	private float radious;
	
	@Override
	void acceptInput() {

		System.out.println("Enter the radious of circle");
		Scanner scan = new Scanner(System.in);
		radious=scan.nextFloat();
	}
	
	@Override
	void calcArea() {

		area= (float)(Math.PI) * radious * radious;
	}
	
	@Override
	void display() {

		System.out.println("The area of circle is q"+area);
	}
}


class Geometry{
	void calcShapes(Shape ref) {
		ref.acceptInput();
		ref.calcArea();
		ref.display();
	}
}


public class Main {
	
public static void main(String[] args) {
		
		Square s = new Square();
		
		Rectangle r = new Rectangle();
		
		Circle c = new Circle();
		
		Geometry g = new Geometry();
		g.calcShapes(s);;
		g.calcShapes(r);
		g.calcShapes(c);
		
	}
	
}
	
	




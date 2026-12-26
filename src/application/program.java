package application;

import java.util.Date;

import model.entities.Department;
import model.entities.Seller;

public class Program {
	
	public static void main(String[] args) {
		
		Department obj = new Department( 1, "books");
		
		Seller seller = new Seller("Bob", "bob@gmail.com", 3, new Date(0), 3000.00 , obj);
		
		System.out.println(seller);
	}
}

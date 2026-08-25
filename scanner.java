package com.pack;

import java.util.Scanner;

public class scanner {

	public static void main(String[] args) {
	
		Scanner s= new Scanner(System.in);
		
		System.out.println("enter username");
		
		String userName = s.nextLine();
		
		System.out.println("Enter Password");
		
		String password = s.nextLine();
		
		// string & character next line, int----nextint()
		
		System.out.println("username is:"+ userName);
		
		System.out.println("password is:"+ password);
		

	}

}

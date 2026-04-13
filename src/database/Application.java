package database;

import java.util.Scanner;

import database.domain.Database;

public class Application {

	private static Scanner scanner = new Scanner(System.in);
	
	public Application() {
		super();
	}

	public static void main(String[] args) {
		boolean keepRunning = true;
		
		while(keepRunning) {
			int mySelection = getMenuSelection();
			
			switch (mySelection) {
			case 0:
				keepRunning = false;
				break;
			case 1:
				Database.displayTableList();
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			default:
				break;
			}
			
		}
		
		System.out.println("Exiting application.");
		scanner.close();
	}
	
	private static int getMenuSelection() {
		System.out.println("Main Menu");
		System.out.println("----------");
		System.out.println("0 - Exit");
		System.out.println("1 - View Table List");
		System.out.println("2 - View a Table");
		System.out.println("3 - Add a table");
		System.out.println("4 - Delete a table");
		
		return scanner.nextInt();
	}

}

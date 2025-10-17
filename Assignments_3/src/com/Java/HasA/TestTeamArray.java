package com.Java.HasA;

import java.util.Scanner;

public class TestTeamArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int choice = 0;
		do {
			System.out.println("1.Add new team\n 2. Display all teams\n ");
			System.out.println("3. Search team by id \n4. Add new player \n5. search a player \n6. Exit");
			System.out.println("Enter a choice:");
			choice = sc.nextInt();

			switch (choice) {
			// Add new team
			case 1:
				boolean status = TeamService.addNewTeam();
				if(status) {
					System.out.println("Team added successfully.");
				}
				else {
					System.out.println("Team not added.");
				}
				break;

			// Display all teams
			case 2:
				TeamService.displayAllTeams();
				break;
				
			// Search team by id
			case 3:
				System.out.println("Enter team id to search: ");
				int tid = sc.nextInt();
				Team t = TeamService.searchTeamById(tid);
				if(t!= null) 
					System.out.println(t);
				else
					System.out.println("Team is not found");	
				
				break;
				
			// Add new player
			case 4:
				System.out.println("Enter Player id:");
				int pid = sc.nextInt();
				System.out.println("Enter Player name:");
				String pname = sc.next();
				System.out.println("Enter Player Speciality:");
				String speciality = sc.next();
				Team t1= TeamService.addNewPlayer();
				if(t1!=null)
					System.out.println("Player Added Sucessfully");
				else
					System.out.println("Not Added ");
				break;
				
			// search a player
			case 5:
				
				break;
				
			// Exit
			case 6:
				System.out.println("ThankYou for visiting.");
				break;

			}

		} while (choice != 6);
	}

}

package com.Java.HasA;

import java.util.Scanner;

public class TeamService {

	static Team[] tarr;
	static int cnt = 0;

	static {
		tarr = new Team[20];
		Player[] plist = new Player[15];

		plist[0] = new Player(11, "Virat Kohali", "Batsman");
		plist[1] = new Player(12, "Rohit Sharma", "Batsman");
		plist[2] = new Player(13, "Hardik Pandya", "Allrounder");
		Player c = new Player(11, "Rohit Sharma", "Batsman");
		tarr[0] = new Team(101, "MI", c, plist, 3);

		Player[] plist1 = new Player[15];
		plist1[0] = new Player(16, "Dravid", "Batsman");
		plist1[1] = new Player(17, "Saurabh", "Batsman");
		plist1[2] = new Player(18, "Sachin", "Allrounder");
		Player c1 = new Player(11, "Sachin", "Allrounder");
		tarr[1] = new Team(100, "RCB", c1, plist1, 3);

		cnt = 3;
	}

	// all new team
	public static boolean addNewTeam() {
		Scanner sc = new Scanner(System.in);

		if (cnt < 20) {
			System.out.println("Enter Team id:");
			int tid = sc.nextInt();
			System.out.println("Enter Team name:");
			String tname = sc.next();

			// cap
			System.out.println("Enter captain Player id:");
			int pid = sc.nextInt();
			System.out.println("Enter captain Player name:");
			String pname = sc.next();
			System.out.println("Enter captain Player Speciality:");
			String speciality = sc.next();
			Player c = new Player(pid, pname, speciality);
			Player plist[] = new Player[15];
			plist[0] = c;
			int i = 1;
			String ans = "y";
			
			// players list
			do {
				System.out.println("Enter Player id:");
				pid = sc.nextInt();
				System.out.println("Enter Player name:");
				pname = sc.next();
				System.out.println("Enter Player Speciality:");
				speciality = sc.next();
				plist[i] = new Player(pid, pname, speciality);
				i++;
				System.out.println("Do you want to add more: ");
				ans= sc.next();
				
			} while (ans.equals("y"));

			// add team obj to team array at position cnt
			tarr[cnt]=new Team(tid,tname,c,plist,i);
			cnt++;
			
			return true;
		}

		return false;
	}
	
	//to display all teams 
	public static void displayAllTeams() {
		for(Team t:tarr) {
			if(t!=null)
				System.out.println(t);
			else
				//System.out.println("");
				break;
		}	
	}

	//search team by id
	public static Team searchTeamById(int tid) {
		for(Team t:tarr) {
			if(t.getTid()==tid) {
				return t;
			}
			else
				break;
		}
		
		return null;
	}

	public static Team addNewPlayer() {
		// TODO Auto-generated method stub
		return null;
	}


	
	

	
	
	
	
	
	
	
	
	

}

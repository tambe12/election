package ds_7;

import java.util.Scanner;

public class Bully {
	public static void main(String[] args) {
		System.out.println("Enter number of process");
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		
		int [] process = new int[n];
		
		System.out.println("Enter process IDs");
		
		for(int i = 0; i < n; i++) {
			process[i] = scanner.nextInt();
		}
		
		System.out.println("Enter process that detects the failure : ");
		int initiator = scanner.nextInt();
		System.out.println("Election process is started");
		
		int max = initiator;
		
		for(int i =0;i < n; i++) {
			if(process[i] > max) {
				System.out.println("Process "+ initiator + " sends message to"+ process[i]);
				max = process[i];
			}
		}
        System.out.println("\nProcess " + max + " becomes the new coordinator");

	}
}


/////////////////////////////////////////////




package ds_7;

import java.util.Scanner;

public class ring {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] process = new int[n];
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            process[i] = sc.nextInt();
        }
        System.out.print("Enter initiator process index (0 to n-1): ");
        int initiator = sc.nextInt();
        System.out.println("\nElection message passing:");

        int max = process[initiator];
        
        int i = initiator;
        do {
        	System.out.println("Process "+ process[i] + " passes the election message");
        	if(process[i]> max) {
        		max = process[i];
        	}
        	
        	i = (i+1)%n;
        }while(i!= initiator);
        
        System.out.println("\nProcess " + max + " becomes coordinator");
	}

}

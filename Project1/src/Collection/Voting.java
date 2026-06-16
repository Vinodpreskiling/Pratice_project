package Collection;

import java.util.*;

public class Voting {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashSet to track voted voters
        HashSet<Integer> votedVoters = new HashSet<>();

        // HashMap to store candidates and votes
        HashMap<String, Integer> votes = new HashMap<>();

        // Initial candidates
        votes.put("Alice", 0);
        votes.put("Bob", 0);
        votes.put("Charlie", 0);

        int choice;

        do {
            System.out.println("\n==== VOTING SYSTEM ====");
            System.out.println("1. Cast Vote");
            System.out.println("2. Count Votes");
            System.out.println("3. Declare Winner");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // CAST VOTE
                    System.out.print("Enter Voter ID: ");
                    int voterId = sc.nextInt();

                    if (votedVoters.contains(voterId)) {
                        System.out.println("You have already voted.");
                    } else {
                        System.out.println("Candidates: " + votes.keySet());
                        System.out.print("Enter Candidate Name: ");
                        String candidate = sc.next();

                        if (votes.containsKey(candidate)) {
                            votes.put(candidate, votes.get(candidate) + 1);
                            votedVoters.add(voterId);
                            System.out.println("Vote Cast Successfully.");
                        } else {
                            System.out.println("Invalid Candidate.");
                        }
                    }
                    break;

                case 2: // COUNT VOTES
                    System.out.println("\n--- Vote Count ---");
                    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue());
                    }
                    break;

                case 3: // DECLARE WINNER
                    String winner = null;
                    int maxVotes = 0;

                    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
                        if (entry.getValue() > maxVotes) {
                            maxVotes = entry.getValue();
                            winner = entry.getKey();
                        }
                    }

                    if (winner != null) {
                        System.out.println("Winner is: " + winner + 
                                           " with " + maxVotes + " votes.");
                    } else {
                        System.out.println("No votes cast.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Voter Class
class Voter {
    private int voterId;
    private String name;
    private int age;
    private String gender;
    private String constituency;
    private boolean hasVoted;
    private LocalDateTime registrationDate;
    
    public Voter(int voterId, String name, int age, String gender, String constituency) {
        this.voterId = voterId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.constituency = constituency;
        this.hasVoted = false;
        this.registrationDate = LocalDateTime.now();
    }
    
    // Getters
    public int getVoterId() { return voterId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getConstituency() { return constituency; }
    public boolean hasVoted() { return hasVoted; }
    
    public void setHasVoted(boolean hasVoted) { this.hasVoted = hasVoted; }
    
    public void displayVoterInfo() {
        System.out.println("Voter ID: " + voterId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Constituency: " + constituency);
        System.out.println("Voting Status: " + (hasVoted ? "Already Voted" : "Not Voted Yet"));
        System.out.println("Registration Date: " + registrationDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
}

// Candidate Class
class Candidate {
    private int candidateId;
    private String name;
    private String party;
    private String constituency;
    private int voteCount;
    private String symbol;
    
    public Candidate(int candidateId, String name, String party, String constituency, String symbol) {
        this.candidateId = candidateId;
        this.name = name;
        this.party = party;
        this.constituency = constituency;
        this.symbol = symbol;
        this.voteCount = 0;
    }
    
    // Getters and Setters
    public int getCandidateId() { return candidateId; }
    public String getName() { return name; }
    public String getParty() { return party; }
    public String getConstituency() { return constituency; }
    public int getVoteCount() { return voteCount; }
    public String getSymbol() { return symbol; }
    
    public void incrementVoteCount() { this.voteCount++; }
    
    public void displayCandidateInfo() {
        System.out.printf("%-10d %-20s %-15s %-10s %-10d\n", 
            candidateId, name, party, symbol, voteCount);
    }
    
    public void displayCandidateForVoting() {
        System.out.printf("%-10d %-20s %-15s %-10s\n", 
            candidateId, name, party, symbol);
    }
}

// Election Class
class Election {
    private String electionName;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private boolean isActive;
    
    public Election(String electionName, LocalDateTime startDate, LocalDateTime endDate) {
        this.electionName = electionName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isActive = true;
    }
    
    public boolean isElectionActive() {
        LocalDateTime now = LocalDateTime.now();
        return isActive && now.isAfter(startDate) && now.isBefore(endDate);
    }
    
    public String getElectionName() { return electionName; }
    public LocalDateTime getStartDate() { return startDate; }
    public LocalDateTime getEndDate() { return endDate; }
    
    public void displayElectionInfo() {
        System.out.println("\n========== ELECTION INFORMATION ==========");
        System.out.println("Election Name: " + electionName);
        System.out.println("Start Date: " + startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("End Date: " + endDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        System.out.println("Status: " + (isElectionActive() ? "ONGOING" : "NOT ACTIVE"));
        System.out.println("==========================================\n");
    }
}

// Vote Class
class Vote {
    private int voteId;
    private int voterId;
    private int candidateId;
    private String constituency;
    private LocalDateTime voteTimestamp;
    private static int voteCounter = 1000;
    
    public Vote(int voterId, int candidateId, String constituency) {
        this.voteId = ++voteCounter;
        this.voterId = voterId;
        this.candidateId = candidateId;
        this.constituency = constituency;
        this.voteTimestamp = LocalDateTime.now();
    }
    
    public void displayVoteInfo() {
        System.out.println("Vote ID: " + voteId);
        System.out.println("Voter ID: " + voterId);
        System.out.println("Candidate ID: " + candidateId);
        System.out.println("Constituency: " + constituency);
        System.out.println("Timestamp: " + voteTimestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
}

// *** RENAMED from OnlineVotingSystem to VotingSystem to avoid duplicate class name ***
class VotingSystem {
    private Map<Integer, Voter> voters = new HashMap<>();
    private Map<Integer, Candidate> candidates = new HashMap<>();
    private List<Vote> votes = new ArrayList<>();
    private Election currentElection;
    private Scanner scanner = new Scanner(System.in);
    private Set<Integer> votedVoters = new HashSet<>();
    
    public VotingSystem() {
        initializeElection();
        initializeSampleData();
    }
    
    private void initializeElection() {
        LocalDateTime start = LocalDateTime.now().minusHours(1);
        LocalDateTime end = LocalDateTime.now().plusDays(7);
        currentElection = new Election("General Election 2024", start, end);
    }
    
    private void initializeSampleData() {
        // Add sample candidates
        addCandidate(new Candidate(1, "Rajesh Kumar", "BJP", "North Delhi", "Lotus"));
        addCandidate(new Candidate(2, "Arvind Kejriwal", "AAP", "North Delhi", "Broom"));
        addCandidate(new Candidate(3, "Ajay Maken", "Congress", "North Delhi", "Hand"));
        addCandidate(new Candidate(4, "Sonia Singh", "BSP", "North Delhi", "Elephant"));
        
        // Add sample voters
        addVoter(new Voter(1001, "Amit Sharma", 25, "Male", "North Delhi"));
        addVoter(new Voter(1002, "Priya Patel", 30, "Female", "North Delhi"));
        addVoter(new Voter(1003, "Rahul Verma", 28, "Male", "North Delhi"));
        addVoter(new Voter(1004, "Neha Gupta", 35, "Female", "North Delhi"));
    }
    
    private void addCandidate(Candidate candidate) {
        candidates.put(candidate.getCandidateId(), candidate);
    }
    
    private void addVoter(Voter voter) {
        voters.put(voter.getVoterId(), voter);
    }
    
    public void registerVoter() {
        System.out.println("\n========== VOTER REGISTRATION ==========");
        
        System.out.print("Enter Voter ID: ");
        int voterId = scanner.nextInt();
        scanner.nextLine();
        
        if (voters.containsKey(voterId)) {
            System.out.println("[ERROR] Voter ID already exists!");
            return;
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        
        if (age < 18) {
            System.out.println("[ERROR] Voter must be at least 18 years old!");
            return;
        }
        
        System.out.print("Enter Gender (M/F): ");
        String gender = scanner.nextLine();
        
        System.out.print("Enter Constituency: ");
        String constituency = scanner.nextLine();
        
        Voter voter = new Voter(voterId, name, age, gender, constituency);
        voters.put(voterId, voter);
        
        System.out.println("[SUCCESS] Voter registered successfully!");
        System.out.println("Your Voter ID is: " + voterId);
    }
    
    public void addNewCandidate() {
        if (!currentElection.isElectionActive()) {
            System.out.println("[ERROR] Cannot add candidates after election has ended!");
            return;
        }
        
        System.out.println("\n========== ADD NEW CANDIDATE ==========");
        
        System.out.print("Enter Candidate ID: ");
        int candidateId = scanner.nextInt();
        scanner.nextLine();
        
        if (candidates.containsKey(candidateId)) {
            System.out.println("[ERROR] Candidate ID already exists!");
            return;
        }
        
        System.out.print("Enter Candidate Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Party Name: ");
        String party = scanner.nextLine();
        
        System.out.print("Enter Constituency: ");
        String constituency = scanner.nextLine();
        
        System.out.print("Enter Election Symbol: ");
        String symbol = scanner.nextLine();
        
        Candidate candidate = new Candidate(candidateId, name, party, constituency, symbol);
        candidates.put(candidateId, candidate);
        
        System.out.println("[SUCCESS] Candidate added successfully!");
    }
    
    public void castVote() {
        if (!currentElection.isElectionActive()) {
            System.out.println("[ERROR] Election is not active right now!");
            System.out.println("Election Period: " + currentElection.getStartDate() + " to " + currentElection.getEndDate());
            return;
        }
        
        System.out.println("\n========== CAST YOUR VOTE ==========");
        
        System.out.print("Enter Voter ID: ");
        int voterId = scanner.nextInt();
        
        Voter voter = voters.get(voterId);
        if (voter == null) {
            System.out.println("[ERROR] Voter not found! Please register first.");
            return;
        }
        
        if (voter.hasVoted()) {
            System.out.println("[ERROR] You have already voted!");
            return;
        }
        
        System.out.println("\nVoter Information:");
        voter.displayVoterInfo();
        
        System.out.println("\nCandidates in your constituency (" + voter.getConstituency() + "):");
        System.out.printf("%-10s %-20s %-15s %-10s\n", "ID", "Name", "Party", "Symbol");
        System.out.println("-".repeat(55));
        
        boolean hasCandidates = false;
        for (Candidate candidate : candidates.values()) {
            if (candidate.getConstituency().equalsIgnoreCase(voter.getConstituency())) {
                candidate.displayCandidateForVoting();
                hasCandidates = true;
            }
        }
        
        if (!hasCandidates) {
            System.out.println("[ERROR] No candidates found in your constituency!");
            return;
        }
        
        System.out.print("\nEnter Candidate ID to vote: ");
        int candidateId = scanner.nextInt();
        
        Candidate selectedCandidate = candidates.get(candidateId);
        if (selectedCandidate == null) {
            System.out.println("[ERROR] Invalid Candidate ID!");
            return;
        }
        
        if (!selectedCandidate.getConstituency().equalsIgnoreCase(voter.getConstituency())) {
            System.out.println("[ERROR] You can only vote for candidates in your constituency!");
            return;
        }
        
        System.out.println("\nYou are voting for:");
        System.out.println("Candidate: " + selectedCandidate.getName());
        System.out.println("Party: " + selectedCandidate.getParty());
        System.out.println("Symbol: " + selectedCandidate.getSymbol());
        
        System.out.print("\nConfirm vote? (Y/N): ");
        scanner.nextLine();
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("Y")) {
            selectedCandidate.incrementVoteCount();
            voter.setHasVoted(true);
            Vote vote = new Vote(voterId, candidateId, voter.getConstituency());
            votes.add(vote);
            votedVoters.add(voterId);
            
            System.out.println("\n[SUCCESS] Your vote has been recorded successfully!");
            System.out.println("Thank you for participating in the democratic process!");
        } else {
            System.out.println("Vote cancelled.");
        }
    }
    
    public void viewResults() {
        System.out.println("\n========== ELECTION RESULTS ==========");
        
        if (currentElection.isElectionActive()) {
            System.out.println("[INFO] Election is still ongoing. Results are not final!");
            System.out.println("Election ends on: " + currentElection.getEndDate());
            System.out.println("\nCurrent Trends (Unofficial):\n");
        } else {
            System.out.println("Final Results:\n");
        }
        
        Map<String, List<Candidate>> constituencyWise = new HashMap<>();
        
        for (Candidate candidate : candidates.values()) {
            constituencyWise.computeIfAbsent(candidate.getConstituency(), k -> new ArrayList<>()).add(candidate);
        }
        
        for (Map.Entry<String, List<Candidate>> entry : constituencyWise.entrySet()) {
            System.out.println("\nConstituency: " + entry.getKey());
            System.out.println("-".repeat(60));
            System.out.printf("%-20s %-15s %-10s\n", "Candidate", "Party", "Votes");
            System.out.println("-".repeat(60));
            
            List<Candidate> constituencyCandidates = entry.getValue();
            constituencyCandidates.sort((c1, c2) -> Integer.compare(c2.getVoteCount(), c1.getVoteCount()));
            
            for (Candidate candidate : constituencyCandidates) {
                System.out.printf("%-20s %-15s %-10d\n", 
                    candidate.getName(), candidate.getParty(), candidate.getVoteCount());
            }
            
            if (!constituencyCandidates.isEmpty()) {
                Candidate winner = constituencyCandidates.get(0);
                System.out.println("\n[WINNER] " + winner.getName() + " (" + winner.getParty() + ")");
                System.out.println("Votes secured: " + winner.getVoteCount());
            }
        }
    }
    
    public void viewAllVoters() {
        System.out.println("\n========== ALL REGISTERED VOTERS ==========");
        if (voters.isEmpty()) {
            System.out.println("No voters registered yet.");
            return;
        }
        
        System.out.printf("%-10s %-20s %-10s %-15s %-15s\n", 
            "Voter ID", "Name", "Age", "Constituency", "Voted");
        System.out.println("-".repeat(70));
        
        for (Voter voter : voters.values()) {
            System.out.printf("%-10d %-20s %-10d %-15s %-15s\n",
                voter.getVoterId(), voter.getName(), voter.getAge(),
                voter.getConstituency(), (voter.hasVoted() ? "YES" : "NO"));
        }
    }
    
    public void viewAllCandidates() {
        System.out.println("\n========== ALL CANDIDATES ==========");
        if (candidates.isEmpty()) {
            System.out.println("No candidates registered.");
            return;
        }
        
        System.out.printf("%-10s %-20s %-15s %-15s %-10s\n", 
            "ID", "Name", "Party", "Constituency", "Votes");
        System.out.println("-".repeat(70));
        
        for (Candidate candidate : candidates.values()) {
            candidate.displayCandidateInfo();
        }
    }
    
    public void viewVoterStatus() {
        System.out.println("\n========== CHECK VOTER STATUS ==========");
        System.out.print("Enter Voter ID: ");
        int voterId = scanner.nextInt();
        
        Voter voter = voters.get(voterId);
        if (voter == null) {
            System.out.println("[ERROR] Voter not found!");
            return;
        }
        
        System.out.println("\n");
        voter.displayVoterInfo();
    }
    
    public void viewElectionInfo() {
        currentElection.displayElectionInfo();
        
        System.out.println("Statistics:");
        System.out.println("Total Registered Voters: " + voters.size());
        System.out.println("Total Votes Cast: " + votedVoters.size());
        System.out.println("Voter Turnout: " + String.format("%.2f", 
            (votedVoters.size() * 100.0 / voters.size())) + "%");
        System.out.println("Total Candidates: " + candidates.size());
    }
    
    public void displayMenu() {
        System.out.println("\n+============================================+");
        System.out.println("|        ONLINE VOTING SYSTEM                |");
        System.out.println("+============================================+");
        System.out.println("| 1. Register New Voter                      |");
        System.out.println("| 2. Add New Candidate                       |");
        System.out.println("| 3. Cast Vote                               |");
        System.out.println("| 4. View Election Results                   |");
        System.out.println("| 5. View All Voters                         |");
        System.out.println("| 6. View All Candidates                     |");
        System.out.println("| 7. Check Voter Status                      |");
        System.out.println("| 8. View Election Information               |");
        System.out.println("| 9. Exit                                    |");
        System.out.println("+============================================+");
    }
    
    public void start() {
        while (true) {
            displayMenu();
            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    registerVoter();
                    break;
                case 2:
                    addNewCandidate();
                    break;
                case 3:
                    castVote();
                    break;
                case 4:
                    viewResults();
                    break;
                case 5:
                    viewAllVoters();
                    break;
                case 6:
                    viewAllCandidates();
                    break;
                case 7:
                    viewVoterStatus();
                    break;
                case 8:
                    viewElectionInfo();
                    break;
                case 9:
                    System.out.println("\nThank you for using the Online Voting System!");
                    System.out.println("Remember: Every vote counts!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("[ERROR] Invalid choice! Please try again.");
            }
            
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
            scanner.nextLine();
        }
    }
}

// Main Class
public class OnlineVotingSystem {
    public static void main(String[] args) {
        System.out.println("+============================================+");
        System.out.println("|     WELCOME TO ONLINE VOTING SYSTEM        |");
        System.out.println("+============================================+");
        System.out.println("|   Secure | Transparent | Democratic        |");
        System.out.println("+============================================+\n");
        
        // *** Updated: instantiate VotingSystem instead of OnlineVotingSystem ***
        VotingSystem votingSystem = new VotingSystem();
        votingSystem.start();
    }
}
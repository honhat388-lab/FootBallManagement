/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package footballmanager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class FootballManager {

    static Scanner sc = new Scanner(System.in);

    // =====================================
    // DATA STORAGE
    // =====================================

    // ID, Name, Age, Nationality, Position,
    // ShirtNo, BaseSalary, PlayerType, Status
    static ArrayList<String[]> playerList = new ArrayList<>();

    // ID, Date, Location, Topic
    static ArrayList<String[]> trainingList = new ArrayList<>();

    // TrainingID, AbsentPlayers
    static ArrayList<String[]> attendanceList = new ArrayList<>();

    // MatchID, Date, Opponent, Type
    static ArrayList<String[]> matchList = new ArrayList<>();

    // MatchID, PlayerID, Goals, Assists,
    // Yellow, Red, Minutes
    static ArrayList<String[]> performanceList = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("FOOTBALL PLAYER MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Manage Players");
            System.out.println("2. Training and Match Management");
            System.out.println("3. Contract and Salary Management");
            System.out.println("4. Reports");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    playerMenu();
                    break;

                case 2:
                    trainingMatchMenu();
                    break;

                case 3:
                    salaryMenu();
                    break;

                case 4:
                    reportMenu();
                    break;

                case 5:
                    exitProgram();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (true);
    }

    // =====================================
    // PLAYER MENU
    // =====================================

    public static void playerMenu() {

        int choice;

        do {

            System.out.println("\n----------- PLAYER MANAGEMENT -----------");

            System.out.println("1. Add Player");
            System.out.println("2. Update Player");
            System.out.println("3. View All Players");
            System.out.println("4. Search Players");
            System.out.println("5. View Player Details");
            System.out.println("0. Back");

            System.out.print("Choose option: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addPlayer();
                    break;

                case 2:
                    updatePlayer();
                    break;

                case 3:
                    viewPlayers();
                    break;

                case 4:
                    searchPlayer();
                    break;

                case 5:
                    viewPlayerDetails();
                    break;
            }

        } while (choice != 0);
    }

    // =====================================
    // TASK S1
    // =====================================

    public static void addPlayer() {

        System.out.println("----------- ADD PLAYER -----------");

        String[] player = new String[9];

        while (true) {

            System.out.print("Player ID: ");

            player[0] = sc.nextLine();

            if (player[0].isEmpty()) {

                System.out.println("ID cannot be empty.");
                continue;
            }

            if (isDuplicatePlayer(player[0])) {

                System.out.println("Duplicate ID.");
                continue;
            }

            break;
        }

        System.out.print("Full Name: ");
        player[1] = sc.nextLine();

        System.out.print("Age: ");
        player[2] = sc.nextLine();

        System.out.print("Nationality: ");
        player[3] = sc.nextLine();

        System.out.print("Position: ");
        player[4] = sc.nextLine();

        while (true) {

            System.out.print("Shirt Number: ");

            player[5] = sc.nextLine();

            if (isDuplicateShirt(player[5])) {

                System.out.println("Shirt Number already exists.");
                continue;
            }

            break;
        }

        System.out.print("Base Salary: ");
        player[6] = sc.nextLine();

        System.out.println("1. Regular Player");
        System.out.println("2. Star Player");

        System.out.print("Choose Player Type: ");

        String type = sc.nextLine();

        if (type.equals("2")) {

            player[7] = "Star Player";

        } else {

            player[7] = "Regular Player";
        }

        System.out.print("Status (Active/Inactive): ");

        player[8] = sc.nextLine();

        System.out.println("[1] Submit [2] Cancel");

        String submit = sc.nextLine();

        if (submit.equals("1")) {

            playerList.add(player);

            System.out.println("Players added successfully.");
        }
    }

    // =====================================
    // TASK S2
    // =====================================

    public static void updatePlayer() {

        System.out.print("Enter Player ID: ");

        String id = sc.nextLine();

        String[] player = null;

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(id)) {

                player = p;
                break;
            }
        }

        if (player == null) {

            System.out.println("Player not found.");
            return;
        }

        System.out.println("Current Information:");

        System.out.println(
                "Name: " + player[1]
                + " | Position: " + player[4]
                + " | No." + player[5]
        );

        System.out.println(
                "Salary: " + player[6]
                + " | Type: " + player[7]
                + " | Status: " + player[8]
        );

        System.out.print("Enter new Position: ");
        player[4] = sc.nextLine();

        System.out.print("Enter new Shirt Number: ");
        player[5] = sc.nextLine();

        System.out.print("Enter new Base Salary: ");
        player[6] = sc.nextLine();

        System.out.print("Enter new Status: ");
        player[8] = sc.nextLine();

        System.out.println("[1] Update [2] Cancel");

        String choice = sc.nextLine();

        if (choice.equals("1")) {

            System.out.println(
                    "The player updated successfully.");
        }
    }
       // =====================================
    // TASK S3
    // =====================================

    public static void viewPlayers() {

        if (playerList.isEmpty()) {

            System.out.println("No players found.");
            return;
        }

        System.out.println("\n----------- PLAYER LIST -----------");

        System.out.printf(
                "%-8s %-20s %-5s %-12s %-8s %-15s %-12s\n",
                "ID",
                "Name",
                "Age",
                "Position",
                "Shirt",
                "Type",
                "Status"
        );

        for (String[] p : playerList) {

            System.out.printf(
                    "%-8s %-20s %-5s %-12s %-8s %-15s %-12s\n",
                    p[0],
                    p[1],
                    p[2],
                    p[4],
                    p[5],
                    p[7],
                    p[8]
            );
        }
    }

    // =====================================
    // TASK S4
    // =====================================

    public static void searchPlayer() {

        System.out.println("----------- SEARCH PLAYERS -----------");

        System.out.println("1. Name");
        System.out.println("2. Position");
        System.out.println("3. Nationality");
        System.out.println("4. Status");

        System.out.print("Choose search type: ");

        int type =
                Integer.parseInt(sc.nextLine());

        System.out.print("Enter keyword: ");

        String keyword =
                sc.nextLine().toLowerCase();

        boolean found = false;

        for (String[] p : playerList) {

            String value = "";

            switch (type) {

                case 1:
                    value = p[1];
                    break;

                case 2:
                    value = p[4];
                    break;

                case 3:
                    value = p[3];
                    break;

                case 4:
                    value = p[8];
                    break;
            }

            if (value.toLowerCase().contains(keyword)) {

                System.out.println(
                        p[0] + " | "
                        + p[1] + " | "
                        + p[4] + " | "
                        + p[8]
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println("No player found.");
        }
    }

    // =====================================
    // TASK S5
    // =====================================

    public static void viewPlayerDetails() {

        System.out.print("Enter Player ID: ");

        String id = sc.nextLine();

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(id)) {

                System.out.println("\n----------- PLAYER DETAILS -----------");

                System.out.println("Player ID: " + p[0]);
                System.out.println("Full Name: " + p[1]);
                System.out.println("Age: " + p[2]);
                System.out.println("Nationality: " + p[3]);
                System.out.println("Position: " + p[4]);
                System.out.println("Shirt Number: " + p[5]);
                System.out.println("Base Salary: " + p[6]);
                System.out.println("Player Type: " + p[7]);
                System.out.println("Status: " + p[8]);

                return;
            }
        }

        System.out.println("Player not found.");
    }

    // =====================================
    // TRAINING + MATCH MENU
    // =====================================

    public static void trainingMatchMenu() {

        int choice;

        do {

            System.out.println("\n----------- TRAINING & MATCH MANAGEMENT -----------");

            System.out.println("1. Create Training Session");
            System.out.println("2. Record Training Attendance");
            System.out.println("3. Create Match Record");
            System.out.println("4. View Training History");
            System.out.println("5. View Match History");
            System.out.println("6. Add / Update Performance");
            System.out.println("0. Back");

            System.out.print("Choose option: ");

            choice =
                    Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    createTraining();
                    break;

                case 2:
                    recordAttendance();
                    break;

                case 3:
                    createMatchRecord();
                    break;

                case 4:
                    viewTrainingHistory();
                    break;

                case 5:
                    viewMatchHistory();
                    break;

                case 6:
                    addPerformance();
                    break;
            }

        } while (choice != 0);
    }

    // =====================================
    // TASK S6
    // =====================================

    public static void createTraining() {

        String[] training = new String[4];

        System.out.print("Training ID: ");
        training[0] = sc.nextLine();

        System.out.print("Date: ");
        training[1] = sc.nextLine();

        System.out.print("Location: ");
        training[2] = sc.nextLine();

        System.out.print("Training Topic: ");
        training[3] = sc.nextLine();

        trainingList.add(training);

        System.out.println(
                "Training session created successfully.");
    }

    // =====================================
    // TASK S7
    // =====================================

    public static void recordAttendance() {

        System.out.print("Training ID: ");

        String trainingId = sc.nextLine();

        int activePlayers = 0;

        for (String[] p : playerList) {

            if (p[8].equalsIgnoreCase("Active")) {

                activePlayers++;
            }
        }

        System.out.println(
                "Total Active Players: "
                + activePlayers);

        System.out.println(
                "Enter absent Player IDs separated by comma");

        String absentPlayers =
                sc.nextLine();

        String[] attendance = {
            trainingId,
            absentPlayers
        };

        attendanceList.add(attendance);

        int absent = 0;

        if (!absentPlayers.trim().isEmpty()) {

            absent =
                    absentPlayers.split(",").length;
        }

        int present =
                activePlayers - absent;

        System.out.println(
                "Attendance recorded successfully.");

        System.out.println(
                "Present: " + present);

        System.out.println(
                "Absent: " + absent);
    }

    // =====================================
    // TASK S8
    // =====================================

    public static void createMatchRecord() {

        String[] match = new String[4];

        System.out.print("Match ID: ");
        match[0] = sc.nextLine();

        System.out.print("Date: ");
        match[1] = sc.nextLine();

        System.out.print("Opponent Team: ");
        match[2] = sc.nextLine();

        System.out.println("1. Friendly");
        System.out.println("2. League");
        System.out.println("3. Cup");

        int type =
                Integer.parseInt(sc.nextLine());

        switch (type) {

            case 1:
                match[3] = "Friendly";
                break;

            case 2:
                match[3] = "League";
                break;

            case 3:
                match[3] = "Cup";
                break;

            default:
                match[3] = "Friendly";
        }

        matchList.add(match);

        System.out.println(
                "Match record created successfully.");
    }

    // =====================================
    // TASK S9
    // =====================================

    public static void viewTrainingHistory() {

        System.out.println(
                "\n----------- TRAINING HISTORY -----------");

        for (String[] tr : trainingList) {

            System.out.printf(
                    "%-10s %-15s %-20s %-20s\n",
                    tr[0],
                    tr[1],
                    tr[2],
                    tr[3]
            );
        }
    }

    // =====================================
    // TASK S10
    // =====================================

    public static void viewMatchHistory() {

        System.out.println(
                "\n----------- MATCH HISTORY -----------");

        for (String[] m : matchList) {

            System.out.printf(
                    "%-10s %-15s %-20s %-15s\n",
                    m[0],
                    m[1],
                    m[2],
                    m[3]
            );
        }
    } 
    // =====================================
    // TASK S11
    // =====================================

    public static void addPerformance() {

        System.out.println(
                "\n----------- ADD / UPDATE PLAYER PERFORMANCE -----------");

        System.out.print("Match ID: ");
        String matchId = sc.nextLine();

        System.out.print("Player ID: ");
        String playerId = sc.nextLine();

        int foundIndex = -1;

        for (int i = 0; i < performanceList.size(); i++) {

            String[] p = performanceList.get(i);

            if (p[0].equalsIgnoreCase(matchId)
                    && p[1].equalsIgnoreCase(playerId)) {

                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {

            String[] old =
                    performanceList.get(foundIndex);

            System.out.println(
                    "Existing Performance:");

            System.out.println(
                    "Goals: " + old[2]
                    + " | Assists: " + old[3]
                    + " | Yellow Cards: " + old[4]);

            System.out.println(
                    "Red Cards: " + old[5]
                    + " | Minutes Played: " + old[6]);

            System.out.println(
                    "[1] Replace [2] Cancel");

            String choice = sc.nextLine();

            if (choice.equals("2")) {

                return;
            }

            performanceList.remove(foundIndex);
        }

        String[] performance =
                new String[7];

        performance[0] = matchId;
        performance[1] = playerId;

        System.out.print("Goals: ");
        performance[2] = sc.nextLine();

        System.out.print("Assists: ");
        performance[3] = sc.nextLine();

        System.out.print("Yellow Cards: ");
        performance[4] = sc.nextLine();

        System.out.print("Red Cards: ");
        performance[5] = sc.nextLine();

        System.out.print("Minutes Played: ");
        performance[6] = sc.nextLine();

        performanceList.add(performance);

        int points =
                calculatePerformancePoints(
                        Integer.parseInt(performance[2]),
                        Integer.parseInt(performance[3]),
                        Integer.parseInt(performance[4]),
                        Integer.parseInt(performance[5]));

        System.out.println(
                "Player performance saved successfully.");

        System.out.println(
                "Performance Points: " + points);
    }

    // =====================================
    // PERFORMANCE POINTS
    // =====================================

    public static int calculatePerformancePoints(
            int goals,
            int assists,
            int yellow,
            int red) {

        return goals * 5
                + assists * 3
                - yellow
                - red * 3;
    }

    // =====================================
    // SALARY MENU
    // =====================================

    public static void salaryMenu() {

        int choice;

        do {

            System.out.println(
                    "\n----------- CONTRACT & SALARY MANAGEMENT -----------");

            System.out.println(
                    "1. Calculate Player Salary");

            System.out.println(
                    "2. Salary Summary Report");

            System.out.println(
                    "0. Back");

            System.out.print(
                    "Choose option: ");

            choice =
                    Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    calculatePlayerSalary();
                    break;

                case 2:
                    salarySummaryReport();
                    break;
            }

        } while (choice != 0);
    }

    // =====================================
    // TASK S12
    // =====================================

    public static void calculatePlayerSalary() {

        System.out.println(
                "\n----------- CALCULATE PLAYER SALARY -----------");

        System.out.print("Enter Month: ");
        String month = sc.nextLine();

        System.out.print("Enter Year: ");
        String year = sc.nextLine();

        System.out.print("Enter Player ID: ");
        String playerId = sc.nextLine();

        String[] player = null;

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(playerId)) {

                player = p;
                break;
            }
        }

        if (player == null) {

            System.out.println(
                    "Player not found.");

            return;
        }

        int totalPoints = 0;

        for (String[] pf : performanceList) {

            if (pf[1].equalsIgnoreCase(playerId)) {

                totalPoints +=
                        calculatePerformancePoints(
                                Integer.parseInt(pf[2]),
                                Integer.parseInt(pf[3]),
                                Integer.parseInt(pf[4]),
                                Integer.parseInt(pf[5]));
            }
        }

        int salary =
                Integer.parseInt(player[6]);

        int bonus =
                totalPoints * 500000;

        int total =
                salary + bonus;

        System.out.println(
                "Player: " + player[1]);

        System.out.println(
                "Type: " + player[7]);

        System.out.println(
                "Base Salary: " + salary);

        System.out.println(
                "Monthly Performance Points: "
                + totalPoints);

        System.out.println(
                "\nSalary Summary:");

        System.out.println(
                "Base Salary: "
                + salary + " VND");

        System.out.println(
                "Performance Bonus: "
                + bonus + " VND");

        System.out.println(
                "Total Salary: "
                + total + " VND");
    }

    // =====================================
    // TASK S13
    // =====================================

    public static void salarySummaryReport() {

        System.out.println(
                "\n----------- SALARY SUMMARY REPORT -----------");

        int totalCost = 0;

        System.out.printf(
                "%-8s %-20s %-15s %-12s %-12s %-12s\n",
                "ID",
                "Name",
                "Type",
                "Salary",
                "Bonus",
                "Total");

        for (String[] player : playerList) {

            int points = 0;

            for (String[] pf : performanceList) {

                if (pf[1].equalsIgnoreCase(player[0])) {

                    points +=
                            calculatePerformancePoints(
                                    Integer.parseInt(pf[2]),
                                    Integer.parseInt(pf[3]),
                                    Integer.parseInt(pf[4]),
                                    Integer.parseInt(pf[5]));
                }
            }

            int salary =
                    Integer.parseInt(player[6]);

            int bonus =
                    points * 500000;

            int total =
                    salary + bonus;

            totalCost += total;

            System.out.printf(
                    "%-8s %-20s %-15s %-12d %-12d %-12d\n",
                    player[0],
                    player[1],
                    player[7],
                    salary,
                    bonus,
                    total);
        }

        System.out.println(
                "\nTotal Monthly Salary Cost: "
                + totalCost + " VND");
    }
        // =====================================
    // REPORT MENU
    // =====================================

    public static void reportMenu() {

        int choice;

        do {

            System.out.println(
                    "\n----------- REPORTS -----------");

            System.out.println(
                    "1. All-time Top Goal Scorers");

            System.out.println(
                    "0. Back");

            System.out.print(
                    "Choose option: ");

            choice =
                    Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    topGoalScorers();
                    break;
            }

        } while (choice != 0);
    }

    // =====================================
    // TASK S14
    // =====================================

    public static void topGoalScorers() {

        if (performanceList.isEmpty()) {

            System.out.println(
                    "No performance data.");

            return;
        }

        HashMap<String, Integer> goalMap =
                new HashMap<>();

        for (String[] p : performanceList) {

            String playerId = p[1];

            int goals =
                    Integer.parseInt(p[2]);

            if (goalMap.containsKey(playerId)) {

                goalMap.put(
                        playerId,
                        goalMap.get(playerId)
                        + goals);

            } else {

                goalMap.put(
                        playerId,
                        goals);
            }
        }

        ArrayList<Map.Entry<String, Integer>> list =
                new ArrayList<>(goalMap.entrySet());

        for (int i = 0; i < list.size() - 1; i++) {

            for (int j = i + 1; j < list.size(); j++) {

                if (list.get(j).getValue()
                        > list.get(i).getValue()) {

                    Map.Entry<String, Integer> temp =
                            list.get(i);

                    list.set(i, list.get(j));

                    list.set(j, temp);
                }
            }
        }

        System.out.println(
                "\n----------- ALL-TIME TOP GOAL SCORERS -----------");

        System.out.printf(
                "%-6s %-10s %-20s %-15s %-10s\n",
                "Rank",
                "PlayerID",
                "Name",
                "Position",
                "Goals");

        int rank = 1;

        for (Map.Entry<String, Integer> entry : list) {

            System.out.printf(
                    "%-6d %-10s %-20s %-15s %-10d\n",
                    rank,
                    entry.getKey(),
                    getPlayerName(entry.getKey()),
                    getPlayerPosition(entry.getKey()),
                    entry.getValue());

            rank++;
        }
    }

    // =====================================
    // TASK S15
    // =====================================

    public static void exitProgram() {

        System.out.println(
                "\n----------- EXIT SYSTEM -----------");

        System.out.println(
                "1. Save and Exit");

        System.out.println(
                "2. Exit without Saving");

        System.out.println(
                "3. Cancel");

        System.out.print(
                "Choose option: ");

        String choice =
                sc.nextLine();

        switch (choice) {

            case "1":

                System.out.println(
                        "Data saved successfully.");

                System.out.println(
                        "Thank you for using the Football Player Management System.");

                System.exit(0);

                break;

            case "2":

                System.out.println(
                        "Exit without saving.");

                System.exit(0);

                break;

            default:

                System.out.println(
                        "Cancelled.");
        }
    }

    // =====================================
    // HELPER METHODS
    // =====================================

    public static boolean isDuplicatePlayer(
            String id) {

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(id)) {

                return true;
            }
        }

        return false;
    }

    public static boolean isDuplicateShirt(
            String shirtNo) {

        for (String[] p : playerList) {

            if (p[5].equalsIgnoreCase(shirtNo)
                    && p[8].equalsIgnoreCase("Active")) {

                return true;
            }
        }

        return false;
    }

    public static boolean isValidDate(
            String date) {

        try {

            SimpleDateFormat sdf =
                    new SimpleDateFormat(
                            "dd/MM/yyyy");

            sdf.setLenient(false);

            sdf.parse(date);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public static String getPlayerName(
            String playerId) {

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(playerId)) {

                return p[1];
            }
        }

        return "Unknown";
    }

    public static String getPlayerPosition(
            String playerId) {

        for (String[] p : playerList) {

            if (p[0].equalsIgnoreCase(playerId)) {

                return p[4];
            }
        }

        return "Unknown";
    }

}
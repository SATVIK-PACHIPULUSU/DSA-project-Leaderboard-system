import java.util.*;
import java.io.*;

class PlayerNode
{
    playerrecords data;
    PlayerNode next;

    public PlayerNode(playerrecords data)
    {
        this.data = data;
        this.next = null;
    }
}

class CustomStack
{
    int[] arr = new int[10];
    int top = -1;

    void push(int val) {
        if (top < 9) arr[++top] = val;
    }
    int pop()
    { return (top >= 0) ? arr[top--] : 0; }
}

// --- CO3: Custom Circular Queue (Array-based) ---
class MatchmakingQueue {
    String[] q = new String[5];
    int front = -1, rear = -1;

    void enqueue(String name) {
        if ((rear + 1) % 5 == front) {
            System.out.println("Queue Full!");
            return;
        }
        if (front == -1) front = 0;
        rear = (rear + 1) % 5;
        q[rear] = name;
        System.out.println(name + " joined the waitlist.");
    }
}

public class Main {
    static PlayerNode head = null; // CO2: Linked List Head
    static int countis = 0;
    static String fileName = "leaderboard.txt";
    static MatchmakingQueue lobby = new MatchmakingQueue();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        loadDataFromFile();

        int choice = 0;
        while (choice != 8) {
            System.out.println("\n--- KL DSA-I PROJECT (Total: " + countis + ") ---");
            System.out.println("1. View Players (Linked List Traversal)");
            System.out.println("2. Sort Leaderboard (Quick Sort)");
            System.out.println("3. Search by ID (Linear Search)");
            System.out.println("4. Matchmaking (Circular Queue)");
            System.out.println("5. Update Score (Custom Stack Undo)");
            System.out.println("6. Mini-Games (Rank Up)");
            System.out.println("7. Reload File");
            System.out.println("8. Save and Exit");
            System.out.print("Choice: ");
            choice = scanner.nextInt();

            if (choice == 1) displayAll();
            else if (choice == 2) handleSort();
            else if (choice == 3) {
                System.out.print("Enter ID: ");
                playerrecords p = searchByID(scanner.nextInt());
                if (p != null) p.display(); else System.out.println("Not found.");
            }
            else if (choice == 4) {
                System.out.print("Enter Name: ");
                lobby.enqueue(scanner.next());
            }
            else if (choice == 5) handleUndoScore(scanner);
            else if (choice == 6) handleMiniGames(scanner);
            else if (choice == 7) loadDataFromFile();
        }
        saveToFile();
    }

    // CO2: Linked List Operations
    public static void addPlayer(playerrecords p)
    {
        PlayerNode newNode = new PlayerNode(p);
        if (head == null) head = newNode;
        else
        {
            PlayerNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
        countis++;
    }

    public static void displayAll() {
        PlayerNode temp = head;
        while (temp != null) {
            temp.data.display();
            temp.next = temp.next;
            temp = temp.next;
        }
    }

    public static playerrecords searchByID(int id) {
        PlayerNode temp = head;
        while (temp != null) {
            if (temp.data.playerid == id) return temp.data;
            temp = temp.next;
        }
        return null;
    }

    // CO1: Quick Sort (Session 7)
    public static void handleSort() {
        if (countis == 0) return;
        playerrecords[] arr = new playerrecords[countis];
        PlayerNode temp = head;
        for (int i = 0; i < countis; i++) {
            arr[i] = temp.data;
            temp = temp.next;
        }
        quickSort(arr, 0, countis - 1);
        System.out.println("\n--- TOP RANKED (Quick Sort) ---");
        for (playerrecords p : arr) p.display();
    }

    public static void quickSort(playerrecords[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(playerrecords[] arr, int low, int high) {
        int pivot = arr[high].playerscore;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].playerscore > pivot) { // Descending
                i++;
                playerrecords temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        playerrecords temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void handleUndoScore(Scanner sc) {
        System.out.print("Enter ID: ");
        playerrecords p = searchByID(sc.nextInt());
        if (p != null) {
            CustomStack stack = new CustomStack();
            stack.push(p.playerscore);
            System.out.print("New Score: ");
            p.playerscore = sc.nextInt();
            System.out.print("Undo? (1=Yes): ");
            if (sc.nextInt() == 1) p.playerscore = stack.pop();
        }
    }

    public static void handleMiniGames(Scanner sc) {
        System.out.print("Enter Player ID to play: ");
        playerrecords p = searchByID(sc.nextInt()); // Using our CO2 Linked List search

        if (p != null) {
            System.out.println("Welcome, " + p.playername + "!");
            System.out.println("1. Heads or Tails (+10 / -5)");
            System.out.println("2. Rock Paper Scissors (+20 / -10)");
            System.out.print("Select Game: ");
            int gameChoice = sc.nextInt();

            if (gameChoice == 1) {
                // --- Heads or Tails Logic ---
                System.out.print("Choose (1 for Heads, 2 for Tails): ");
                int userMove = sc.nextInt();
                int result = (int) (Math.random() * 2) + 1;
                System.out.println("Result: " + (result == 1 ? "Heads" : "Tails"));

                if (userMove == result) {
                    System.out.println("Winner! +10 Points");
                    p.playerscore += 10;
                    p.level++; // Increment Level (Course Objective CO6)
                } else {
                    System.out.println("Loser! -5 Points");
                    p.playerscore = Math.max(0, p.playerscore - 5);
                }
            }
            else if (gameChoice == 2)
            {
                // --- Rock Paper Scissors Logic ---
                System.out.print("1. Rock, 2. Paper, 3. Scissors: ");
                int userMove = sc.nextInt();
                int compMove = (int) (Math.random() * 3) + 1;
                String[] moves = {"", "Rock", "Paper", "Scissors"};
                System.out.println("Computer chose: " + moves[compMove]);

                if (userMove == compMove)
                {
                    System.out.println("It's a Tie!");
                }
                else if ((userMove == 1 && compMove == 3) || (userMove == 2 && compMove == 1) || (userMove == 3 && compMove == 2)) {
                    System.out.println("Victory! +20 Points");
                    p.playerscore += 20;
                    p.level++;
                }
                else
                    {
                    System.out.println("Defeat! -10 Points");
                    p.playerscore = Math.max(0, p.playerscore - 10);
                }
            }
        }
        else
        {
            System.out.println("Player ID not found in the Linked List.");
        }
    }
    public static void loadDataFromFile()
    {
        try
        {
            head = null; countis = 0;
            File f = new File(fileName);
            if (!f.exists()) return;
            Scanner fs = new Scanner(f);
            while (fs.hasNextLine())
            {
                String[] d = fs.nextLine().split(",");
                addPlayer(new playerrecords(Integer.parseInt(d[0]), d[1], Integer.parseInt(d[2]), Integer.parseInt(d[3])));
            }
            fs.close();
        }
        catch (Exception e)
        {
            System.out.println("Load Error");
        }
    }

    public static void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName));
            PlayerNode temp = head;
            while (temp != null)
            {
                pw.println(temp.data.playerid + "," + temp.data.playername + "," + temp.data.playerscore + "," + temp.data.level);
                temp = temp.next;
            }
            pw.close();
            System.out.println("Progress Saved.");
        } catch (Exception e) { System.out.println("Save Error"); }
    }
}
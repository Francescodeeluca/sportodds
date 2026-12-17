import java.io.BufferedReader; // Reads the messages received from the server
import java.io.InputStreamReader; // Converts the byte stream into characters
import java.io.PrintWriter; // Sends messages to the server
import java.net.Socket; // Connection to the server
import java.util.Scanner; // Reads keyboard input

public class QuoteClient {
    private static final String SERVER = "localhost"; // Server address
    private static final int PORT = 1234; // Connection port

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER, PORT); // Opens the connection
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()) // Receives data from the server
            );
            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true // Sends data to the server
            );
            Scanner keyboard = new Scanner(System.in) // Reads the user's input
        ) {
            System.out.println(input.readLine()); // Displays the server's welcome message

            String command = "";

            do {
                // Displays the main menu
                System.out.println("\n===== MENU SPORTODDS =====");
                System.out.println("1. List events");
                System.out.println("2. Event odds");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                String choice = keyboard.nextLine().trim(); // Reads the choice

                switch (choice) {
                    case "1":
                        command = "LIST"; // Requests the list of events
                        break;
                    case "2":
                        System.out.print("Enter the event ID (E1, E2, E3): ");
                        String id = keyboard.nextLine().trim(); // Reads the ID
                        command = "QUOTE " + id; // Builds the command for the server
                        break;
                    case "3":
                        command = "EXIT"; // Requests disconnection
                        break;
                    default:
                        System.out.println("Invalid option.");
                        continue; // Returns to the menu without sending requests
                }

                output.println(command); // Sends the command to the server

                if (command.equals("EXIT")) {
                    System.out.println(input.readLine()); // Reads the closing message
                } else {
                    String response;
                    while ((response = input.readLine()) != null
                            && !response.equals("END")) {
                        System.out.println(response); // Displays the received response
                    }
                }
            } while (!command.equals("EXIT")); // Keeps going until Exit is chosen

        } catch (Exception e) {
            System.out.println("Connection error: " + e.getMessage());
            System.out.println("Make sure the server is running on port " + PORT + ".");
        }
    }
}
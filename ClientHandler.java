import java.io.BufferedReader; // Reads the data received from the client
import java.io.IOException; // Handles input/output exceptions
import java.io.InputStreamReader; // Converts the byte stream into characters
import java.io.PrintWriter; // Sends data to the client
import java.net.Socket; // Connection between client and server
import java.util.LinkedHashMap; // Map that preserves insertion order
import java.util.Map; // Interface for handling key-value pairs

public class ClientHandler implements Runnable { // Handles a single client in a thread
    private final Socket clientSocket; // Socket associated with the client

    // Static map containing the events and their odds
    private static final Map<String, String> events = new LinkedHashMap<>();

    static {
        // Adds the available events
        events.put("E1", "Milan FC vs Lazio FC | 1: 1.80 | X: 3.40 | 2: 4.20");
        events.put("E2", "Roma FC vs Carucci FC | 1: 2.10 | X: 3.20 | 2: 3.50");
        events.put("E3", "Inter FC vs Boccardi FC | 1: 1.65 | X: 3.60 | 2: 4.80");
    }

    public ClientHandler(Socket socket) {
        this.clientSocket = socket; // Stores the given socket
    }

    @Override
    public void run() { // Method run by the thread
        try (
            BufferedReader input = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()) // Reads the client's messages
            );
            PrintWriter output = new PrintWriter(
                clientSocket.getOutputStream(), true // Sends messages to the client with automatic flush
            )
        ) {
            output.println("Welcome to SportOdds!"); // Welcome message

            String request;
            while ((request = input.readLine()) != null) { // Keeps going while the client sends data
                request = request.trim(); // Removes leading and trailing spaces
                System.out.println("Received: " + request); // Prints the request on the server

                if (request.equalsIgnoreCase("LIST")) { // Request for the event list
                    output.println("AVAILABLE EVENTS:");
                    for (Map.Entry<String, String> event : events.entrySet()) {
                        output.println(event.getKey() + " - " + event.getValue()); // Sends each event
                    }
                    output.println("END"); // Signals the end of the response

                } else if (request.toUpperCase().startsWith("QUOTE ")) { // Request for odds
                    String id = request.substring(6).trim().toUpperCase(); // Extracts the event ID

                    if (events.containsKey(id)) { // Checks whether the event exists
                        output.println("EVENT: " + events.get(id)); // Sends the event data
                        output.println("SIMULATED DATA");
                    } else {
                        output.println("ERROR: event not found."); // Non-existent ID
                    }
                    output.println("END");

                } else if (request.equalsIgnoreCase("EXIT")) { // Disconnection request
                    output.println("Connection closed. Goodbye!");
                    break; // Breaks out of the loop

                } else {
                    output.println("ERROR: invalid command."); // Unrecognized command
                    output.println("END");
                }
            }
        } catch (IOException e) {
            System.out.println("Client communication error: " + e.getMessage());
        } finally {
            try {
                clientSocket.close(); // Closes the connection
            } catch (IOException e) {
                System.out.println("Error closing the socket: " + e.getMessage());
            }
            System.out.println("Client disconnected."); // Confirms the disconnection
        }
    }
}
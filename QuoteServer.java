import java.io.IOException; // Handles input/output exceptions
import java.net.ServerSocket; // Socket used by the server to accept connections
import java.net.Socket; // Connection with a single client

public class QuoteServer {
    private static final int PORT = 1234; // Port the server listens on

    public static void main(String[] args) {
        System.out.println("SPORTODDS - SERVER");
        System.out.println("Starting server...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) { // Creates the server on the given port
            System.out.println("Server listening on port " + PORT);

            while (true) { // Keeps the server running
                Socket clientSocket = serverSocket.accept(); // Waits for a client to connect
                System.out.println("New client connected: " + clientSocket.getInetAddress()); // Shows the client's address

                Thread thread = new Thread(new ClientHandler(clientSocket)); // Creates a thread to handle the client
                thread.start(); // Starts the thread
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage()); // Handles any errors
        }
    }
}
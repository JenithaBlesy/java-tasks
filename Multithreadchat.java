import java.io.*;
import java.net.*;
import java.util.*;

public class Multithreadchat {
    // Server-side logic
    public static class ServerApp implements Runnable {
        public void run() {
            try (ServerSocket serverSocket = new ServerSocket(12345)) {
                System.out.println("Server started. Waiting for clients...");
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected.");

                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println("Client says: " + message);
                    out.println("Server received: " + message);
                }

                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Client-side logic
    public static class ClientApp implements Runnable {
        public void run() {
            try {
                // Give server time to start
                Thread.sleep(1000);

                Socket socket = new Socket("localhost", 12345);
                BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                System.out.println("Connected to server. Type a message:");

                String input;
                while ((input = consoleReader.readLine()) != null) {
                    out.println(input);
                    String response = in.readLine();
                    System.out.println(response);
                }

                socket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Thread serverThread = new Thread(new ServerApp());
        Thread clientThread = new Thread(new ClientApp());

        serverThread.start();
        clientThread.start();
    }
}

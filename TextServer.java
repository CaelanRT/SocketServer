/*
    Name: Andrew Caelan Roberge-Toll
    Student Number: 041041131
*/

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TextServer {
    public static void main(String[] args) {

        int port = 18990;
        boolean shutdown = false;
        
        try (ServerSocket server = new ServerSocket(port); Scanner scanner = new Scanner(System.in)) {

            System.out.printf("TextServer listening on port %d...\n", port);

            while (!shutdown) {

                try (Socket s = server.accept(); PrintWriter out = new PrintWriter(s.getOutputStream(), true);) {
                    System.out.printf("Client connected: %s\n", s.getInetAddress());

                    boolean goodbye = false;

                    while (!goodbye) {
                        // read user input
                        System.out.printf(">");
                        String input = scanner.nextLine();

                        input = input.trim();
                        input = input.toLowerCase();

                        // send to client
                        out.println(input);

                        if (out.checkError()) {
                            goodbye = true;
                            System.out.println("Client disconnected. Waiting for next client...");
                        }

                        // check if goodbye
                        if ("goodbye".equals(input)) {
                            goodbye = true;
                            System.out.println("Client disconnected. Waiting for next client...");
                        } else if ("shutdown".equals(input)) {
                            goodbye = true;
                            shutdown = true;
                        }
                    }
                    
                } catch (BindException e) {
                    System.out.println(e.getMessage() + " Waiting for next client...");
                } catch (SocketTimeoutException e) {
                    System.out.println(e.getMessage() + " Waiting for next client...");
                } catch (SocketException e) {
                    System.out.println(e.getMessage() + " Waiting for next client...");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Server shutting down.");

    }

}
/*
    Name: Andrew Caelan Roberge-Toll
    Student Number: 041041131
*/

import java.io.*;
import java.net.*;

public class TextServer {
    public static void main(String[] args) {

        int port = 18990;
        boolean shutdown = false;
        
        try (ServerSocket server = new ServerSocket(port)) {

            System.out.printf("TextServer listening on port %d...\n", port);

            while (shutdown) {

                try (Socket s = server.accept(); BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF_8")); PrintWriter out = new PrintWriter(s.getOutputStream(), true);) {
                    System.out.printf("Client connected: %s", s.getInetAddress());
                    
                    String line;

                    while ((line = in.readLine()) != null) {

                        line = line.trim();
                        line = line.toLowerCase();

                        System.out.printf("> %s\n", line);

                        out.println(line);

                        if ("goodbye".equals(line)) {
                            System.out.println("Client disconnected. Waiting for next client...");
                            break;
                        } else if ("shutdown".equals(line)) {
                            shutdown = true;
                            break;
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
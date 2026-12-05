/*
    Name: Andrew Caelan Roberge-Toll
    Student Number: 041041131
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class TextClient {
    public static void main(String[] args) {

        boolean shutdown = false;
  
        try (Socket s = new Socket()) {
            s.connect(new InetSocketAddress("localhost", 18990), 3_000);
            s.setSoTimeout(5_000);

            try (BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF_8")); PrintWriter out = new PrintWriter(s.getOutputStream(), true); Scanner scanner = new Scanner(System.in)) {

                while (shutdown) {
                    System.out.printf(">");
                    String input = scanner.nextLine();

                    out.println(input);

                    String line;

                    while ((line = in.readLine()) != null) {
                        System.out.printf("Server: %s", line);

                        if ("goodbye".equals(line) || "shutdown".equals(line)) {
                        shutdown = true;
                        break;
                    }
                    }

                    
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Connection closed");
        

    }
}
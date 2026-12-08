/*
    Name: Andrew Caelan Roberge-Toll
    Student Number: 041041131
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class TextClient {
    public static void main(String[] args) {

        boolean shutdown = false;
  
        try (Socket s = new Socket()) {
            s.connect(new InetSocketAddress("localhost", 18990), 3_000);
            //s.setSoTimeout(5_000);

            try (BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF-8"));) {

                System.out.printf("Connected to server %s\n", s.getInetAddress());

                while (!shutdown) {

                    String line;

                    while ((line = in.readLine()) != null) {
                        System.out.printf("Server: %s\n", line);

                        if ("goodbye".equals(line) || "shutdown".equals(line)) {
                        shutdown = true;
                        break;
                    }
                    }

                    
                }

            }

        } catch (SocketTimeoutException e) {
            System.out.printf("Error: %s\n", e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Connection closed");
        

    }
}
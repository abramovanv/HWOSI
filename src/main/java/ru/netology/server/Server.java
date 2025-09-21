package ru.netology.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {
        System.out.println("started");
        int port = 443;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));) {

                    out.println("Write your name");
                    final String name = in.readLine();
                    out.println("Are you child? (yes/no)");
                    final String age = in.readLine();
                    out.println("Are you from Russia? (yes/no)");
                    final String country = in.readLine();

                    if (age.equals("yes") && country.equals("yes")) {
                        out.println("Welcome to the kids area,"+ name +"! Let's play! "+clientSocket.getPort());
                    } else {out.println("Welcome to the adult zone, "+name+"! Have a good rest, or a good working day!"+clientSocket.getPort());}

                }
            }
        }
    }
}

package ru.netology.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {

        String host = "netology.homework";
        int port = 443;
        try (Socket clientSocket = new Socket(host, port);
             PrintWriter out = new
                     PrintWriter(clientSocket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new
                     InputStreamReader(clientSocket.getInputStream()))) {
            Scanner scanner = new Scanner(System.in);

            System.out.println(in.readLine());
            String name = scanner.nextLine();
            out.println(name);

            System.out.println(in.readLine());
            String age = scanner.nextLine();
            out.println(age);

            System.out.println(in.readLine());
            String country = scanner.nextLine();
            out.println(country);

            System.out.println(in.readLine());


        }

    }


}

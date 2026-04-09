package com.thepowermisha.client;

import java.util.Scanner;

public class ConsoleCommandReader implements Runnable {
    private final ChatClient client;

    public ConsoleCommandReader(ChatClient client) {
        this.client = client;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        printHelp();

        while (client.isRunning()) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                client.stop();
                break;
            }

            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            if ("-h".equals(line)) {
                client.stop();
                break;
            }

            if (line.startsWith("-m ")) {
                String messageText = line.substring(3).trim();

                if (messageText.isEmpty()) {
                    System.out.println("Message text is empty");
                    continue;
                }

                client.sendMessage(messageText);
                continue;
            }

            System.out.println("Unknown command");
            printHelp();
        }
    }

    private void printHelp() {
        System.out.println("Available commands:");
        System.out.println("-m <text> : send a message");
        System.out.println("-h        : exit application");
    }
}
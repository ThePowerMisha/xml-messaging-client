package com.thepowermisha.client;

import com.thepowermisha.xml.XmlMessageBuilder;
import com.thepowermisha.config.Config;
import com.thepowermisha.dto.ServerResponse;
import com.thepowermisha.xml.XmlMessageParser;

import java.io.*;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

public class ChatClient {
    private final Config config;
    private Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private volatile boolean running = true;

    public ChatClient(Config config) {
        this.config = config;
    }

    public void start() {
        try {
            connect();
            System.out.println("Connected to server " + config.getHost() + ":" + config.getPort());

            Thread consoleThread = new Thread(new ConsoleCommandReader(this), "console-reader");
            consoleThread.start();

            consoleThread.join();
        } catch (IOException e) {
            System.out.println("Can't connect to server: " + config.getHost() + ":" + config.getPort() + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Client stop working");
        } finally {
            stop();
        }
    }

    private void connect() throws IOException {
        socket = new Socket(config.getHost(), config.getPort());

        in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
    }

    public synchronized void sendMessage(String text) {
        if (!running) {
            System.out.println("Client already stopped");
            return;
        }

        try {
            String user = System.getProperty("user.name");
            String xmlRequest = XmlMessageBuilder.buildRequest(user, text);

            out.write(xmlRequest);
            out.newLine();
            out.flush();

            String responseXml = in.readLine();
            if (responseXml == null) {
                System.out.println("Server closed connection");
                stop();
                return;
            }

            ServerResponse response = XmlMessageParser.parseResponse(responseXml);

            if (response.getCode() == 0) {
                System.out.println("Message accepted: " + response.getReason());
            } else {
                System.out.println("Message rejected: " + response.getReason());
            }

        } catch (SocketException e) {
            System.out.println("Connection to server was lost: " + e.getMessage());
            stop();
        } catch (Exception e) {
            System.out.println("Error while sending message: " + e.getMessage());
        }
    }

    public void stop() {
        running = false;

        closeQuietly(in);
        closeQuietly(out);

        if (socket != null && !socket.isClosed()) {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }

        System.out.println("Client stopped");
    }

    public boolean isRunning() {
        return running;
    }

    private void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException ignored) {
            }
        }
    }
}

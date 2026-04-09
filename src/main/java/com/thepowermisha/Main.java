package com.thepowermisha;

import com.thepowermisha.client.ChatClient;
import com.thepowermisha.config.Config;

public class Main {
    public static void main(String[] args) {
        Config config = Config.load();
        ChatClient client = new ChatClient(config);
        client.start();
    }
}
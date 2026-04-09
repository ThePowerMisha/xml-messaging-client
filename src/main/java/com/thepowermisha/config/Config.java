package com.thepowermisha.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private final String host;
    private final int port;

    public Config(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public static Config load() {
        Properties properties = new Properties();

        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new RuntimeException("config.properties was not found in resources");
            }

            properties.load(is);

            String host = properties.getProperty("server.host", "localhost");
            int port = Integer.parseInt(properties.getProperty("server.port", "8080"));

            return new Config(host, port);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

}

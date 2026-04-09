package com.thepowermisha.dto;

public class ServerResponse {
    private final int code;
    private final String reason;

    public ServerResponse(int code, String reason) {
        this.code = code;
        this.reason = reason;
    }

    public int getCode() {
        return code;
    }

    public String getReason() {
        return reason;
    }
}
package com.example.neoteric;

import java.time.LocalDateTime;


public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String Request;
    private String message;
    private String path;

    public ErrorResponse(int status, String error, String message, String path, String Request) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.Request = Request;
        this.message = message;
        this.path = path;
    }

    // getters & setters
    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getRequest() { return Request; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
}

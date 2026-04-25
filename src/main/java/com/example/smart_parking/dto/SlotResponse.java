package com.example.smart_parking.dto;

public class SlotResponse {

    private Long id;
    private String type;
    private String status;

    public SlotResponse(Long id, String type, String status) {
        this.id = id;
        this.type = type;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getType() { return type; }
    public String getStatus() { return status; }
}
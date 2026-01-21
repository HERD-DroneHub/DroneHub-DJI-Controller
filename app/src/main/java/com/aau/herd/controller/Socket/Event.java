package com.aau.herd.controller.Socket;

public class Event {

    private DroneState droneState;
    private String content;
    private String type;
    private byte[] screenshot;

    public Event(DroneState droneState, String content, String type, byte[] screenshot) {
        this.droneState = droneState;
        this.content = content;
        this.type = type;
        this.screenshot = screenshot;
    }

    public DroneState getDroneState() {
        return droneState;
    }

    public String getContent() {
        return content;
    }

    public String getType() {
        return type;
    }

    public byte[] getImage() {return screenshot; }
}

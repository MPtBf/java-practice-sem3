package ru.urfu.lotov.smartdevices.exception;

public class DeviceUnchargedException extends DeviceStateException {
    public DeviceUnchargedException(String message){
        super(message);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */


import java.util.Comparator;

// Class representing a station in the network
public class Station {

    public Station() {
    }
    private int id = 1000;
    private String name;
    private CircularDoublyLinkedList<Station> metroLine;
    private int numberOfPlatforms;
    private String facilities;
    private String accessibilityFeatures;
    private int averageDailyPassengerCount;
    private String operatingHours;
    // For doubly linked list purposes
 private int time;

    public Station(String name) {
        this.name = name;
    }

    public Station(String name, int id) {
        this.name = name;
        this.id = id ;
    }
 
    public Station(int id, int time, String name, CircularDoublyLinkedList<Station> metroLine, int numberOfPlatforms, String facilities, String accessibilityFeatures, int averageDailyPassengerCount, String operatingHours) {
        this.id = id;
        this.name = name;
        this.metroLine = metroLine;
        this.numberOfPlatforms = numberOfPlatforms;
        this.facilities = facilities;
        this.accessibilityFeatures = accessibilityFeatures;
        this.averageDailyPassengerCount = averageDailyPassengerCount;
        this.operatingHours = operatingHours;
        
        this.time =time;
    }

    // Getters and setters can be added as needed

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CircularDoublyLinkedList<Station> getMetroLine() {
        return metroLine;
    }

    public void setMetroLine(CircularDoublyLinkedList<Station> metroLine) {
        this.metroLine = metroLine;
    }

    public int getNumberOfPlatforms() {
        return numberOfPlatforms;
    }

    public void setNumberOfPlatforms(int numberOfPlatforms) {
        this.numberOfPlatforms = numberOfPlatforms;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setFacilities(String facilities) {
        this.facilities = facilities;
    }

    public String getAccessibilityFeatures() {
        return accessibilityFeatures;
    }

    public void setAccessibilityFeatures(String accessibilityFeatures) {
        this.accessibilityFeatures = accessibilityFeatures;
    }

    public int getAverageDailyPassengerCount() {
        return averageDailyPassengerCount;
    }

    public void setAverageDailyPassengerCount(int averageDailyPassengerCount) {
        this.averageDailyPassengerCount = averageDailyPassengerCount;
    }

    public String getOperatingHours() {
        return operatingHours;
    }

    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }

   

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }
}

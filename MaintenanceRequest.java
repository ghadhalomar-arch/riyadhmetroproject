/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
public class MaintenanceRequest {

    private String issue;
    private String Station;
    private String urgencyText;
    int priority;
    AHeap AHeap;

    public MaintenanceRequest() {
    }

    public MaintenanceRequest(String issue, String Station, String urgencyText, int priority) {
        this.issue = issue;
        this.Station = Station;
        this.urgencyText = urgencyText;
        this.priority = getpriorty(urgencyText);
        MaintenanceRequest MaintenanceRequest = new MaintenanceRequest(issue, Station, urgencyText, priority);
    }

    public int getpriorty(String urgencyText) {

        if (urgencyText.equals("Critical")) {
            return 4;
        }
        if (urgencyText.equals("High")) {
            return 3;
        }
        if (urgencyText.equals("Medium")) {
            return 2;
        }
        if (urgencyText.equals("Low")) {
            return 1;
        } else {
            return 0;
        }

    }

    public String getIssue() {
        return issue;
    }

    public void updateUrgency(String newUrgency) {

        this.priority = getpriorty(newUrgency);
    }

    public String getStation() {
        return Station;
    }

    public void setStation(String Station) {
        this.Station = Station;
    }

    public String getUrgencyText() {
        return urgencyText;
    }

    public void setUrgencyText(String urgencyText) {
        this.urgencyText = urgencyText;
    }

    public AHeap getAHeap() {
        return AHeap;
    }

    public void setAHeap(AHeap AHeap) {
        this.AHeap = AHeap;
    }
}

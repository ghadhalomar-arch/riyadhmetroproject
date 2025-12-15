/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
public class MaintenanceSystem {
//Pq

    int teamcount = 1;
    MaintenanceRequest MaintenanceRequest = new MaintenanceRequest();

    public void AddNewMaintenanceRequest(MaintenanceRequest MaintenanceRequest, String urgencyText) {
        int pr = MaintenanceRequest.getpriorty(urgencyText);
        MaintenanceRequest.AHeap.insert(pr, MaintenanceRequest);

    }

    public void AssignWorkToNextavAilableTeam() {
        System.out.println("the Maintenance Request" + MaintenanceRequest.AHeap.removemax().getValue() + teamcount);
        teamcount++;

    }

    public void PrintMostCriticalPendingRequest() {

        System.out.println(MaintenanceRequest.AHeap.max().getValue());
    }

    public void DisplayAllPendingMaintenance() {
        MaintenanceRequest.AHeap.print();

    }

    public void UpdatePriorityOfExistingRequest(String issue, String urgencyTex) {
        // Temporary array to store all nodes
        int heapSize = MaintenanceRequest.AHeap.size();
        AHNode<Integer, MaintenanceRequest>[] tempArray = new AHNode[heapSize];

        // 1. Remove all nodes and store in array
        for (int i = 0; i < heapSize; i++) {
            tempArray[i] = MaintenanceRequest.AHeap.removemax();
        }

        // 2. Process each node
        for (int i = 0; i < heapSize; i++) {
            AHNode<Integer, MaintenanceRequest> node = tempArray[i];
            MaintenanceRequest request = node.getValue();

            if (request.getIssue().equals(issue)) {
                // Update this request
                int newPriority = request.getpriorty(urgencyTex);
                // Update request's internal state
                request.setUrgencyText(urgencyTex);
                // Insert with NEW priority
                MaintenanceRequest.AHeap.insert(newPriority, request);
            } else {
                // Insert with ORIGINAL priority
                MaintenanceRequest.AHeap.insert(node.getKey(), request);
            }
        }
    }
}

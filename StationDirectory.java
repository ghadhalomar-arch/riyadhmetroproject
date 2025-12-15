/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

import java.lang.reflect.AccessFlag;

/**
 *
 * @author ghadh
 */
public class StationDirectory {

    private BST<Integer, Station> stations;

    public StationDirectory() {
        stations = new BST<>();
    }

    public void AddNewStationToDirectory(Station Station) {
        stations.insert(Station.getId(), Station);
    }

    public Station SearchStationByID(Station Station) {
        return stations.find(Station.getId());

    }

    public void findStationsInRange(int startId, int endId) {
        BSTNode<Integer, Station> root = stations.getRoot(); // get the root
        findInRangeHelper(root, startId, endId);
    }

    private void findInRangeHelper(BSTNode<Integer, Station> node, int startId, int endId) {
        if (node == null) {
            return;
        }
        if (node.getKey() > startId) {
            findInRangeHelper(node.getLeft(), startId, endId);
        } else if (node.getKey() >= startId && node.getKey() <= endId) {
            System.out.println("rstaion:" + node.getData());
        } else if (node.getKey() < startId) {
            findInRangeHelper(node.getRight(), startId, endId);
        }
    }

    public void UpdateStationInformation(Station Station, String name, int time) {
        stations.find(Station.getId());
        Station.setName(name);
        Station.setTime(time);
    }

    public void RemoveStation(Station Station) {
        stations.remove(Station.getId());
    }

    public void DisplayAllStations() {
        stations.print();
    }

    public Station FindMinIDStation(Station Station) {
        BSTNode<Integer, Station> current = stations.getRoot();

        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current.getData();

    }

    public Station FindMaxIDStation() {
        BSTNode<Integer, Station> current = stations.getRoot();

        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getData();

    }

    public boolean CheckIfStationIDExists(Station Station) {
        if (SearchStationByID(Station) == null) {
            return false;
        } else {
            return true;
        }
    }

}

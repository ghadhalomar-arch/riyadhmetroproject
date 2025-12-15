/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
public class TicketingSystem {
//Q

     LinkedQueue<Passengers>[] machines;
    private int toltelWaiting = 0;
    private int servedCount = 0;

    public TicketingSystem(int nummachines) {
        machines = new LinkedQueue[nummachines];
        for (int i = 0; i < nummachines; i++) {
            machines[i] = new LinkedQueue<Passengers>();

        }
    }

    public void AddNewPassenger(int machinesindex, Passengers Passenger) {
        machines[machinesindex].enqueue(Passenger);
        servedCount++;
        toltelWaiting += Passenger.getWaitingTime();
    }

    public void ServeNextPassenger(int machinesindex, Passengers Passenger) {
        if (toltelWaiting == 0) {
            machines[machinesindex].dequeue();

        }
    }

    public void WhoIsNextForAMachine(int machinesindex, Passengers Passenger) {
        machines[machinesindex].frontValue();

    }

    public void PrintAllPassenger(int machinesindex) {
        LinkedQueue<Passengers> temp = new LinkedQueue();
        while (machines[machinesindex].length() > 0) {
            System.out.println(machines[machinesindex].frontValue());
            temp.enqueue(machines[machinesindex].dequeue());
        }
        while (temp.length() > 0) {
            machines[machinesindex].enqueue(temp.dequeue());

        }
    }

    public int Averagewaitingtime() {

        return toltelWaiting / servedCount;

    }

}

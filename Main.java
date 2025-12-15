/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

/**
 *
 * @author ghadh
 */
import java.util.Scanner;


/**
 * Main class for Riyadh Metro Management System Integrates: TicketingSystem,
 * MaintenanceSystem, MetroNetwork (3 circular lines), StationDirectory
 *
 * You can implement those classes with the data structures described in the
 * project.
 */
public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Subsystems (must be implemented separately)
        TicketingSystem ticketing = new TicketingSystem(input.nextInt());
        MaintenanceSystem maintenance = new MaintenanceSystem();
        MetroNetwork metro = new MetroNetwork();
        StationDirectory directory = new StationDirectory();
        // ... you can add more classes or data
        while (true) {
            printMainScreen();
            int selection = input.nextInt();
            // each one print a special menu
            switch (selection) {
                case 1:
                    ticketingMenu(ticketing);
                    break;
                case 2:
                    maintenanceMenu(maintenance);
                    break;
                case 3:
                    metroMenu(metro);
                    break;
                case 4:
                    directoryMenu(directory);
                    break;
                case 5:
                    integrationMenu(ticketing, metro, directory, maintenance);
                    break;
                case 6:
                    System.out.println("Exiting the system...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMainScreen() {
        System.out.println("\n=====================================");
        System.out.println(" Riyadh Metro Management System");
        System.out.println("=====================================");
        System.out.println("1. Ticketing & Passenger Processing");
        System.out.println("2. Maintenance Management System");
        System.out.println("3. Metro Lines & Station Network");
        System.out.println("4. Station Directory & Search");
        System.out.println("5. Exit ");
        System.out.print("Choose an option: ");
    }
    // -------------------------
    // Ticketing Menu
    // -------------------------

    private static void ticketingMenu(TicketingSystem ticketing) {

        while (true) {
            System.out.println("\n--- Ticketing & Passenger Processing ---");
            System.out.println("1. Add new passenger to a machine");
            System.out.println("2. Serve next passenger at a machine");
            System.out.println("3. Who is next (peek) for a machine");
            System.out.println("4. Display all waiting passengers");
            System.out.println("5. Display waiting counts per machine");
            System.out.println("6. Average waiting time (assume 2 minutes per served passenger)");
            System.out.println("7. Back to main menu");
            System.out.print("Choose: ");

            int c = input.nextInt();
            input.nextLine(); // clear newline

            switch (c) {

                // --------- ADD PASSENGER ---------
                case 1: {
                    System.out.print("Enter machine index: ");
                    int m = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter passenger name: ");
                    String name = input.nextLine();

                    Passengers p = new Passengers(name);
                    ticketing.AddNewPassenger(m, p);

                    System.out.println("Passenger added.");
                    break;
                }

                // --------- SERVE PASSENGER ---------
                case 2: {
                    System.out.print("Enter machine index: ");
                    int m = input.nextInt();
                    input.nextLine();

                    ticketing.ServeNextPassenger(m, null);
                    System.out.println("Next passenger served.");
                    break;
                }

                // --------- WHO IS NEXT ---------
                case 3: {
                    System.out.print("Enter machine index: ");
                    int m = input.nextInt();
                    input.nextLine();

                    ticketing.WhoIsNextForAMachine(m, null);
                    break;
                }

                // --------- PRINT ALL PASSENGERS ---------
                case 4: {
                    System.out.print("Enter machine index: ");
                    int m = input.nextInt();
                    input.nextLine();

                    ticketing.PrintAllPassenger(m);
                    break;
                }

                // --------- WAITING COUNT ---------
                case 5: {
                    System.out.println("Waiting passengers per machine:");
                    for (int i = 0; i < ticketing.machines.length; i++) {
                        System.out.println("Machine " + i + ": "
                                + ticketing.machines[i].length());
                    }
                    break;
                }

                // --------- AVERAGE WAITING TIME ---------
                case 6: {
                    int avg = ticketing.Averagewaitingtime();
                    System.out.println("Average waiting time = " + (avg * 2) + " minutes");
                    break;
                }

                // --------- BACK ---------
                case 7:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // -------------------------
    // Maintenance Menu
    // -------------------------
    private static void maintenanceMenu(MaintenanceSystem maintenance) {
        while (true) {
            System.out.println("\n--- Maintenance Management ---");
            System.out.println("1. Submit new maintenance request");
            System.out.println("2. Assign work to next available team");
            System.out.println("3. View most critical pending request (peek)");
            System.out.println("4. Display all pending maintenance (sorted by priority)");
            System.out.println("5. Update priority of existing request");
            System.out.println("6. Back to main menu");
            System.out.print("Choose: ");
            int c = input.nextInt();
            input.nextLine();
            switch (c) {
                // --------- 1. SUBMIT REQUEST ---------
                case 1: {
                    System.out.print("Enter request description (Issue): ");
                    String issue = input.nextLine();

                    System.out.print("Enter station name: ");
                    String stationName = input.nextLine();

                    System.out.print("Enter urgency text (Critical, High, Medium, Low): ");
                    String urgency = input.nextLine();

                    // يتم إنشاء كائن MaintenanceRequest بالوسائط المطلوبة (4 وسائط في ملفك المرفق)
                    // سيتم إعطاء قيمة 0 للأولوية، وسيتم حساب الأولوية الصحيحة داخل الدالة AddNewMaintenanceRequest
                    // (بافتراض أن الدالة AddNewMaintenanceRequest في MaintenanceSystem تتعامل مع الكائن بالشكل الصحيح)
                    MaintenanceRequest newRequest = new MaintenanceRequest(issue, stationName, urgency, 0);

                    // استخدام الدالة الموجودة في ملف MaintenanceSystem.java المرفق
                    maintenance.AddNewMaintenanceRequest(newRequest, urgency);
                    System.out.println("Maintenance request submitted successfully.");
                    break;
                }

                // --------- 2. ASSIGN NEXT WORK ---------
                case 2: {
                    // استخدام الدالة الموجودة في ملف MaintenanceSystem.java المرفق
                    maintenance.AssignWorkToNextavAilableTeam();
                    break;
                }

                // --------- 3. VIEW CRITICAL (PEEK) ---------
                case 3: {
                    // استخدام الدالة الموجودة في ملف MaintenanceSystem.java المرفق
                    maintenance.PrintMostCriticalPendingRequest();
                    break;
                }

                // --------- 4. DISPLAY ALL ---------
                case 4: {
                    // استخدام الدالة الموجودة في ملف MaintenanceSystem.java المرفق
                    maintenance.DisplayAllPendingMaintenance();
                    break;
                }

                // --------- 5. UPDATE PRIORITY ---------
                case 5: {
                    System.out.print("Enter the request description (Issue) to update: ");
                    String issueToFind = input.nextLine();

                    System.out.print("Enter the new urgency text (Critical, High, Medium, Low): ");
                    String newUrgency = input.nextLine();

                    // استخدام الدالة الموجودة في ملف MaintenanceSystem.java المرفق
                    maintenance.UpdatePriorityOfExistingRequest(issueToFind, newUrgency);
                    System.out.println("Update attempt completed.");
                    break;
                }

                // --------- 6. BACK ---------
                case 6: {
                    return;
                }

                default: {
                    System.out.println("Invalid choice!");
                }
            }

        }
    }
    // -------------------------
    // Metro Lines & Network Menu
    // -------------------------

    private static void metroMenu(MetroNetwork metro) {
        while (true) {
            System.out.println("\n--- Metro Lines & Station Network ---");
            System.out.println("Choose line: 1. Orange (Line 1) 2. Yellow (Line 2) 3. Green (Line 3) 4.Back");
            System.out.print("Line: ");
            int lineChoice = input.nextInt();
            input.nextLine();
            CircularLine line = null;
            String lineName = "";
            switch (lineChoice) {
                case 1:
                    line = metro.line1;
                    lineName = "Line 1 (Orange)";
                    break;
                case 2:
                    line = metro.line2;
                    lineName = "Line 2 (Yellow)";
                    break;
                case 3:
                    line = metro.line3;
                    lineName = "Line 3 (Green)";
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid line.");
                    continue;
            }
            while (true) {
                System.out.println("\n--- " + lineName + " ---");
                System.out.println("1. Add station at beginning");
                System.out.println("2. Add station at end");
                System.out.println("3. Insert station between two stations");
                System.out.println("4. Remove station");
                System.out.println("5. Find station");
                System.out.println("6. Display forward");
                System.out.println("7. Display backward");
                System.out.println("8. Count stations");
                System.out.println("9. Shortest route between two stations (same line)");
                System.out.println("10. Duration time between two stations (includes 2min per station wait)");
                System.out.println("11. Back to lines selection");
                System.out.print("Choose: ");
                int opt = input.nextInt();
                input.nextLine();
                switch (opt) {
                    case 1: // Add station at beginning
                        System.out.print("Enter station name: ");
                        String stationNameBegin = input.nextLine();
                        Station newStationBegin = new Station(stationNameBegin);
                        line.AddStationAtBeginning(newStationBegin);
                        break;

                    case 2: // Add station at end
                        System.out.print("Enter station name: ");
                        String stationNameEnd = input.nextLine();
                        Station newStationEnd = new Station(stationNameEnd);
                        line.AddStationAtEnd(newStationEnd);
                        break;

                    case 3: // Insert station between two stations
                        System.out.print("Enter station name: ");
                        String stationNameInsert = input.nextLine();
                        Station newStationInsert = new Station(stationNameInsert);
                        System.out.print("Enter index to insert at: ");
                        int indexInsert = input.nextInt();
                        input.nextLine();
                        line.insertStationAtIndex(newStationInsert, indexInsert);
                        break;

                    case 4: // Remove station
                        System.out.print("Enter station name to remove: ");
                        String stationNameRemove = input.nextLine();
                        Station stationRemove = new Station(stationNameRemove);
                        line.RemoveStation(stationRemove);
                        break;

                    case 5: // Find station
                        System.out.print("Enter station name to find: ");
                        String stationNameFind = input.nextLine();
                        Station stationFind = new Station(stationNameFind);
                        line.FindStation(stationFind);
                        break;

                    case 6: // Display forward
                        line.DisplayForward(); // Example for line1
                        break;

                    case 7: // Display backward
                        line.DisplayBackward(); // Example for line1
                        break;

                    case 8: // Count stations
                        System.out.println("Total stations: " + line.CountStations());
                        break;

                    case 9: // Shortest route between two stations
                        // Implement route logic here
                        break;

                    case 10: // Duration time between two stations
                        // Implement duration logic here
                        break;

                    case 11: // Back to lines selection
                        return;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
// to be implemented by you

            }
        }
    }
    // -------------------------
    // Station Directory Menu
    // -------------------------

    private static void directoryMenu(StationDirectory directory) {
        while (true) {
            System.out.println("\n--- Station Directory & Search ---");
            System.out.println("1. Add new station to directory");
            System.out.println("2. Search station by ID");
            System.out.println("3. Find stations within ID range");
            System.out.println("4. Update station information");
            System.out.println("5. Remove station");
            System.out.println("6. Display all stations (sorted by ID)");
            System.out.println("7. Find min ID station");
            System.out.println("8. Find max ID station");
            System.out.println("9. Check if station ID exists");
            System.out.println("10. Back to main menu");
            System.out.print("Choose: ");
            int c = input.nextInt();
            input.nextLine();
            switch (c) {
// to be implemented by you
                case 1: {
                    System.out.print("Enter station ID: ");
                    int id = input.nextInt();
                    input.nextLine(); // clear newline

                    System.out.print("Enter station name: ");
                    String name = input.nextLine();

                    Station newStation = new Station(name, id);
                    directory.AddNewStationToDirectory(newStation);
                    System.out.println("Station added successfully.");
                    break;
                }
                case 2: {
                    System.out.print("Enter station ID to search: ");
                    int id = input.nextInt();
                    input.nextLine();

                    Station foundStation = directory.SearchStationByID(new Station("", id));
                    if (foundStation != null) {
                        System.out.println("Found station: " + foundStation);
                    } else {
                        System.out.println("Station not found.");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter start ID: ");
                    int startId = input.nextInt();
                    System.out.print("Enter end ID: ");
                    int endId = input.nextInt();
                    input.nextLine();

                    directory.findStationsInRange(startId, endId);
                    break;
                }
                case 4: {
                    System.out.print("Enter station ID to update: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter new station name: ");
                    String newName = input.nextLine();

                    System.out.print("Enter new station time: ");
                    int newTime = input.nextInt();
                    input.nextLine();

                    Station tempStation = new Station("", id);
                    directory.UpdateStationInformation(tempStation, newName, newTime);
                    System.out.println("Station updated successfully.");
                    break;
                }
                case 5: {
                    System.out.print("Enter station ID to remove: ");
                    int id = input.nextInt();
                    input.nextLine();

                    Station tempStation = new Station("", id);
                    directory.RemoveStation(tempStation);
                    System.out.println("Station removed successfully.");
                    break;
                }
                case 6: {
                    directory.DisplayAllStations();
                    break;
                }
                case 7: {
                    Station minStation = directory.FindMinIDStation(null);
                    if (minStation != null) {
                        System.out.println("Min ID station: " + minStation);
                    } else {
                        System.out.println("No stations found.");
                    }
                    break;
                }
                case 8: {
                    Station maxStation = directory.FindMaxIDStation();
                    if (maxStation != null) {
                        System.out.println("Max ID station: " + maxStation);
                    } else {
                        System.out.println("No stations found.");
                    }
                    break;
                }
                case 9: {
                    System.out.print("Enter station ID to check: ");
                    int id = input.nextInt();
                    input.nextLine();

                    Station tempStation = new Station("", id);
                    boolean exists = directory.CheckIfStationIDExists(tempStation);
                    if (exists) {
                        System.out.println("Station exists.");
                    } else {
                        System.out.println("Station does not exist.");
                    }
                    break;
                }
                case 10: {
                    // Simply return to go back to the main menu
                    return;
                }

            }
        }
    }
    // -------------------------

    private static void integrationMenu(TicketingSystem ticketing, MetroNetwork metro, StationDirectory directory, MaintenanceSystem maintenance) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

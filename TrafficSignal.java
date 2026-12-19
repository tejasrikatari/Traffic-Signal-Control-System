import java.util.Scanner;

public class TrafficSignal {

    public static void main(String[] args)
            throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 8) {

            System.out.println("\n===== TRAFFIC SIGNAL CONTROL SYSTEM =====");
            System.out.println("1. Red Signal");
            System.out.println("2. Yellow Signal");
            System.out.println("3. Green Signal");
            System.out.println("4. Vehicle Management");
            System.out.println("5. Traffic Density");
            System.out.println("6. Emergency Vehicle Priority");
            System.out.println("7. Automatic Signal Timing");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            // Input Validation
            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input! Enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("RED SIGNAL - STOP");
                    break;

                case 2:
                    System.out.println("YELLOW SIGNAL - WAIT");
                    break;

                case 3:
                    System.out.println("GREEN SIGNAL - GO");
                    break;

                case 4:
                    System.out.print("Enter number of vehicles: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Vehicle Input!");
                        sc.next();
                        break;
                    }

                    int vehicles = sc.nextInt();

                    if (vehicles < 0) {
                        System.out.println("Invalid Vehicle Count");
                    } else {
                        System.out.println("Total Vehicles: " + vehicles);
                    }
                    break;

                case 5:
                    System.out.print("Enter traffic density: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Input!");
                        sc.next();
                        break;
                    }

                    int density = sc.nextInt();

                    if (density < 0) {
                        System.out.println("Invalid Density");
                    } else if (density <= 10) {
                        System.out.println("LOW TRAFFIC - 20 Seconds");
                    } else if (density <= 30) {
                        System.out.println("MEDIUM TRAFFIC - 40 Seconds");
                    } else {
                        System.out.println("HIGH TRAFFIC - 60 Seconds");
                    }
                    break;

                case 6:
                    System.out.println("1. Ambulance");
                    System.out.println("2. Fire Engine");
                    System.out.println("3. Police Vehicle");
                    System.out.print("Select Emergency Vehicle: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Input!");
                        sc.next();
                        break;
                    }

                    int emergency = sc.nextInt();

                    if (emergency >= 1 && emergency <= 3) {
                        System.out.println("EMERGENCY PRIORITY ACTIVATED");
                        System.out.println("Please Give Way!");
                    } else {
                        System.out.println("Invalid Choice");
                    }
                    break;

                case 7:
                    System.out.println("AUTOMATIC SIGNAL SWITCHING");

                    System.out.println("RED LIGHT - STOP");
                    Thread.sleep(3000);

                    System.out.println("YELLOW LIGHT - WAIT");
                    Thread.sleep(2000);

                    System.out.println("GREEN LIGHT - GO");
                    Thread.sleep(3000);

                    System.out.println("SIGNAL CYCLE COMPLETED");
                    break;

                case 8:
                    System.out.println("System Exited. Thank You!");
                    break;

                default:
                    System.out.println("Invalid Menu Choice! Try Again.");
            }
        }

        sc.close();
    }
}
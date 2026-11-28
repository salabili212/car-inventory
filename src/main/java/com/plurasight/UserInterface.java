package com.plurasight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserInterface {
    private Dealership dealership;
    private DealershipFileManager dealershipFileManager;

    public void display() {
        this.dealership = init();
        int userInput;
        Scanner scanner = new Scanner(System.in);
        do {

            String mainMenu = "1 - Find vehicles within a price range\n" +
                    "2 - Find vehicles by make / model\n" +
                    "3 - Find vehicles by year range\n" +
                    "4 - Find vehicles by color\n" +
                    "5 - Find vehicles by mileage range\n" +
                    "6 - Find vehicles by type (car, truck, SUV, van)\n" +
                    "7 - List ALL vehicles\n" +
                    "8 - Add a vehicle\n" +
                    "9 - Remove a vehicle\n" +
                    "99 - Quit";
            System.out.println(mainMenu);
            userInput = getUserInputForMenu(new Scanner(System.in));

            switch (userInput) {
                case 1 -> processGetVehicleByPrice(scanner, this.dealership);
                case 2 -> processGetVehicleByMakeModel(scanner, this.dealership);
                case 3 -> processGetVehicleByYear(scanner, this.dealership);
                case 4 -> processGetVehicleByColor(scanner, this.dealership);
                case 5 -> processGetVehicleByMileage(scanner, this.dealership);
                case 6 -> processGetVehicleByType(scanner, this.dealership);
                case 7 -> processGetAllVehicle(this.dealership);
                case 8 -> processAddVehicle(scanner, this.dealership);
                case 9 -> processRemoveVehicle(scanner, this.dealership);
                case 99 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }

        } while (userInput != 99);
    }


    public void processGetVehicleByPrice(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Maximum Price: ");
                BigDecimal max = scanner.nextBigDecimal();
                System.out.println("Minimum Price: ");
                BigDecimal min = scanner.nextBigDecimal();

                vehicles = dealership.getVehicleByPrice(min, max);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    //Get all the vehicles by make and model
    public void processGetVehicleByMakeModel(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Make: ");
                String make = scanner.nextLine();
                System.out.println("Model: ");
                String model = scanner.nextLine();

                vehicles = dealership.getVehicleByMakeModel(make, model);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    public void processGetVehicleByYear(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Maximum: ");
                int max = scanner.nextInt();
                System.out.println("Minimum: ");
                int min = scanner.nextInt();

                vehicles = dealership.getVehicleByYear(min, max);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    public void processGetVehicleByColor(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Color: ");
                String color = scanner.nextLine();

                vehicles = dealership.getVehicleByColor(color);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    public void processGetVehicleByMileage(Scanner scanner,Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Maximum: ");
                int max = scanner.nextInt();
                System.out.println("Minimum: ");
                int min = scanner.nextInt();

                vehicles = dealership.getVehicleByMileage(min,max);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    public void processGetVehicleByType(Scanner scanner,Dealership dealership) {
        boolean stopTakingInput = false;
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        do {
            try {
                System.out.println("Maximum: ");
                String vehicleType = scanner.nextLine();

                vehicles = dealership.getVehicleByType(vehicleType);
                stopTakingInput = true;

            } catch (InputMismatchException i) {
                System.out.println("Invalid input try again.");
                scanner.nextLine();
            }
        } while (!stopTakingInput);
        displayVehicles(vehicles);
    };

    public void processGetAllVehicle(Dealership dealership) {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles = dealership.getAllVehicles();
        displayVehicles(vehicles);
    };

    public void processAddVehicle(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        Vehicle vehicle;
        do {
            try {
                System.out.println("Please fill out all fields to add a vehicle:");
                System.out.println("Vin: "); int vin = scanner.nextInt();
                System.out.println("Year: "); int year = scanner.nextInt(); scanner.nextLine();
                System.out.println("Make: "); String make = scanner.nextLine().trim();
                System.out.println("Model: "); String model = scanner.nextLine();
                System.out.println("VehicleType: "); String vehicleType = scanner.nextLine();
                System.out.println("color: "); String color = scanner.nextLine();
                System.out.println("Mileage: "); int odometer = scanner.nextInt();
                System.out.println("Price: "); BigDecimal price = scanner.nextBigDecimal();

                vehicle = new Vehicle(vin,year,make,model,vehicleType,color,odometer,price);
                dealership.addVehicle(vehicle);

                System.out.println("Press Enter to stop adding, or press any other character to continue adding another vehicle.");
                String checkContinueAdding = scanner.nextLine().trim();
                if (checkContinueAdding.isEmpty()){
                    stopTakingInput = true;
                }

            } catch (InputMismatchException i) {
                System.out.println("Invalid Input.. please make sure of the input type.:).");
            }
        }while (!stopTakingInput);

    };

    public void processRemoveVehicle(Scanner scanner, Dealership dealership) {
        boolean stopTakingInput = false;
        Vehicle vehicle;
        do {
            try {
                System.out.println("Please fill out all fields to remove a vehicle:");
                System.out.println("Vin: "); int vin = scanner.nextInt();
                System.out.println("Year: "); int year = scanner.nextInt(); scanner.nextLine();
                System.out.println("Make: "); String make = scanner.nextLine().trim();
                System.out.println("Model: "); String model = scanner.nextLine();
                System.out.println("VehicleType: "); String vehicleType = scanner.nextLine();
                System.out.println("color: "); String color = scanner.nextLine();
                System.out.println("Mileage: "); int odometer = scanner.nextInt();
                System.out.println("Price: "); BigDecimal price = scanner.nextBigDecimal();

                vehicle = new Vehicle(vin,year,make,model,vehicleType,color,odometer,price);
                dealership.removeVehicle(vehicle);

                System.out.println("Press Enter to stop adding, or press any other character to continue removing another vehicle.");
                String checkContinueRemoving = scanner.nextLine().trim();
                if (checkContinueRemoving.isEmpty()){
                    stopTakingInput = true;
                }

            } catch (InputMismatchException i) {
                System.out.println("Invalid Input.. please make sure of the input type.:).");
            }
        }while (!stopTakingInput);
    };


    private void displayVehicles(ArrayList<Vehicle> vehicles){
        int number = 0;
        if(vehicles.size() > 0){
            for (Vehicle v: vehicles){
                System.out.println("Car Number: " + number++);
                System.out.println("Vin: " + v.getVin());
                System.out.println("Year: " + v.getYear());
                System.out.println("Make: " + v.getMake());
                System.out.println("Model: " + v.getModel());
                System.out.println("vehicleType: " + v.getVehicleType());
                System.out.println("Color: " + v.getColor());
                System.out.println("Mileage: " + v.getOdometer());
                System.out.println("Price: $" + v.getPrice());

            }
        }
    }

    private Dealership init() {
        dealershipFileManager = new DealershipFileManager();
        Dealership dealership;

        dealership = dealershipFileManager.getDealership();
        if(this.dealership == null){
            System.out.println("Could not load the dealership...");
            return null;
        }

        return dealership;
    }

    public int getUserInputForMenu(Scanner scanner) {
        boolean correctInput = false;
        int userInput = 0;
        do {
            try {
                userInput = scanner.nextInt();
                scanner.nextLine();
                if ((userInput > 0 && userInput < 10) || userInput == 99) {
                    correctInput = true;
                } else {
                    System.out.println("Invalid option.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input try again :).");
                scanner.nextLine();
            }
        } while (!correctInput);
        return userInput;


    }
}

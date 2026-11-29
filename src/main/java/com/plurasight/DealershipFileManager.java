package com.plurasight;
import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;

public class DealershipFileManager {
    private String dealershipsFilePath = "src/main/resources/inventory.csv";


    public Dealership getDealership(){
        Dealership dealership = null;
        Vehicle vehicle;

        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(dealershipsFilePath));
            String dealershipInfoText = bufferedReader.readLine();
            if(dealershipInfoText != null){
                String[] dealershipInfo = dealershipInfoText.split("\\|");
                dealership = new Dealership(dealershipInfo[0],dealershipInfo[1],dealershipInfo[2]);

            }else{
                bufferedReader.close();
                return null;
            }



            String vehiclesInfoString = bufferedReader.readLine();
            while( vehiclesInfoString != null){

                String[] vehiclesInfo =vehiclesInfoString.split("\\|");
                vehicle = new Vehicle(Integer.parseInt(vehiclesInfo[0]),Integer.
                        parseInt(vehiclesInfo[1]),vehiclesInfo[2],vehiclesInfo[3],
                        vehiclesInfo[4],vehiclesInfo[5],Integer.parseInt(vehiclesInfo[6]),
                        new BigDecimal(vehiclesInfo[7]));

                dealership.addVehicle(vehicle);

                vehiclesInfoString = bufferedReader.readLine();

            }
            bufferedReader.close();


        }catch (Exception e){
            System.out.println("Please check the dealershipsFilePath" + e);
        }

        return dealership;
    }

    public void saveDealership(Dealership dealership){
        ArrayList<Vehicle> vehicles;

        try{
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.dealershipsFilePath));
            String dealershipInfo = dealership.getName() + "|" + dealership.getAddress() + "|" + dealership.getPhone();
            bufferedWriter.write(dealershipInfo);
            bufferedWriter.newLine();
            String vehicleInfo;
            vehicles = dealership.getAllVehicles();
            for (Vehicle v: vehicles){
                vehicleInfo = v.getVin() + "|" + v.getYear() + "|" + v.getMake() + "|" + v.getModel() + "|" +
                        v.getVehicleType() + "|" + v.getColor() + "|" + v.getOdometer() + "|" + v.getPrice();
                bufferedWriter.write(vehicleInfo);
                bufferedWriter.newLine();

            }
            bufferedWriter.close();



        }catch (Exception e){
            System.out.println("Could not save the dealership: " + e.getMessage());
        }

    }




}
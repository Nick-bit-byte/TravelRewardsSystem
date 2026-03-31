
package travelrewardssystem;

import javax.swing.JOptionPane;

public class Traveler {
    
    // Step 1: Class attributes to store traveler data
    String travelerName;
    int age;
    String destination;

    // Step 2: Constructor that sets values using the 'this' keyword
    public Traveler(String travelerName, int age, String destination) {
        this.travelerName = travelerName; 
        this.age = age;
        this.destination = destination;
    }

    // Step 3: Method to calculate points (miles multiplied by 1.5)
    public int calculatePoints(int miles) {
        return (int) (miles * 1.5);
    }

    // Step 4: Static method to show shared agency info
    public static void displayAgencyInfo() {
        System.out.println("Welcome to World-Wide Travel Agency - Open 24/7.");
    }

    // Step 4: Non-static method to show specific traveler details
    public void showTravelerDetails() {
        System.out.println("Traveler Name: " + this.travelerName);
        System.out.println("Destination: " + this.destination);
    }

    // Step 5: Main method to run the program and get user input
    public static void main(String[] args) {
        
        // Show the agency name first
        Traveler.displayAgencyInfo();

        // Ask the user for their information
        String name = JOptionPane.showInputDialog("Enter Traveler Name:");
        String ageInput = JOptionPane.showInputDialog("Enter Age:");
        String dest = JOptionPane.showInputDialog("Enter Destination:");
        String milesInput = JOptionPane.showInputDialog("How many miles did you fly?");

        // Convert the input text into numbers
        int age = Integer.parseInt(ageInput);
        int miles = Integer.parseInt(milesInput);

        // Create the traveler object and calculate their rewards
        Traveler myTraveler = new Traveler(name, age, dest);
        int totalPoints = myTraveler.calculatePoints(miles);

        // Display the final results
        myTraveler.showTravelerDetails();
        System.out.println("Total Reward Points: " + totalPoints);
    }
}

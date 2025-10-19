/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.telecombilling;

/**
 *
 * @author MUSHABE ALLOYSIUS
 */
public class TelecomBilling {

    public static void main(String[] args) {
        // Constants
        final double SERVICE_CHARGE_RATE = 0.10; // 10% service charge
        final int CALL_RATE_PER_SECOND = 200;    // UGX 200 per second
        final int AIRTIME_LOADED = 10000;        // UGX 10,000
        final int CALL_DURATION_MINUTES = 5;     // 5 minutes
        final int CALL_DURATION_SECONDS = CALL_DURATION_MINUTES * 60; // Convert to seconds
        
        // Calculate service charge (10% of airtime loaded)
        double serviceCharge = AIRTIME_LOADED * SERVICE_CHARGE_RATE;
        
        // Calculate call cost
        int callCost = CALL_DURATION_SECONDS * CALL_RATE_PER_SECOND;
        
        // Calculate total deductions
        double totalDeductions = serviceCharge + callCost;
        
        // Calculate remaining balance
        double balance = AIRTIME_LOADED - totalDeductions;
        
        // Display results
        System.out.println("=== TELECOM BILLING SYSTEM ===");
        System.out.println("Airtime Loaded: UGX " + AIRTIME_LOADED);
        System.out.println("Service Charge (10%): UGX " + serviceCharge);
        System.out.println("Call Duration: " + CALL_DURATION_MINUTES + " minutes (" + CALL_DURATION_SECONDS + " seconds)");
        System.out.println("Call Cost (" + CALL_RATE_PER_SECOND + " UGX/sec): UGX " + callCost);
        System.out.println("Total Deductions: UGX " + totalDeductions);
        System.out.println("Remaining Balance: UGX " + balance);
    }
}

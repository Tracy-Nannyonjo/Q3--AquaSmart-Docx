public class SmartMeter {
    // Encapsulated private fields
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    /**
     * Constructor initializes meter details and automatically opens the valve
     */
    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = true; 
    }

    /**
     * Loads a token, re-opens the valve if closed, and returns the updated balance
     */
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            this.valveOpen = true; // Re-opens the valve if it was locked out
        }
        return this.creditBalance;
    }

    /**
     * Records water consumption. Each litre costs UGX 50.
     * Automatically safely shuts down the valve if balance drops to or below zero.
     */
    public boolean recordConsumption(double litres) {
        // If the valve is already closed or credit is 0, reject request immediately
        if (!valveOpen || creditBalance <= 0) {
            return false;
        }

        double totalCost = litres * 50.0; // Rate is 50 UGX per litre

        if (totalCost >= creditBalance) {
            // Consumption completely exhausts or exceeds the remaining credit balance
            this.creditBalance = 0.0;
            this.valveOpen = false; // System safety shutdown sequence
            return true; 
        } else {
            // Sufficient balance exists for standard operation
            this.creditBalance -= totalCost;
            return true;
        }
    }

    // Encapsulation Getters for testing verification
    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}
public class SmartMeterTest {
    public static void main(String[] args) {
        System.out.println("====== STARTING AQUASMART METER BEHAVIOR TESTS ======\n");

        // Test 1: Test that consuming beyond credit successfully shuts down the valve
        System.out.println("--- Test 1: Simulating Credit Exhaustion ---");
        SmartMeter meter = new SmartMeter("KIS-KAL-001", 500.0); // 500 UGX opening balance
        System.out.println("Initial State -> Balance: UGX " + meter.getCreditBalance() + ", Valve Open: " + meter.isValveOpen());
        
        // Attempting to consume 12 Litres (12 * 50 = 600 UGX), which exceeds 500 UGX balance
        System.out.println("Action: Attempting to dispense 12 Litres (Costs UGX 600)...");
        boolean status1 = meter.recordConsumption(12);
        
        System.out.println("Result -> Dispense Status: " + status1);
        System.out.println("Post-Condition -> Balance: UGX " + meter.getCreditBalance() + ", Valve Open: " + meter.isValveOpen());
        
        if (!meter.isValveOpen() && meter.getCreditBalance() == 0.0) {
            System.out.println(">> TEST 1 PASSED: Valve successfully isolated on zero credit.");
        } else {
            System.out.println(">> TEST 1 FAILED.");
        }
        System.out.println("----------------------------------------------------\n");


        // Test 2: Test that loading a fresh token successfully updates balance and re-opens a closed valve
        System.out.println("--- Test 2: Simulating Token Recharge & Valve Recovery ---");
        System.out.println("Current State -> Valve Open: " + meter.isValveOpen());
        
        System.out.println("Action: Loading a fresh token voucher worth UGX 2,500...");
        meter.loadToken(2500.0);
        
        System.out.println("Post-Condition -> Balance: UGX " + meter.getCreditBalance() + ", Valve Open: " + meter.isValveOpen());
        
        if (meter.isValveOpen() && meter.getCreditBalance() == 2500.0) {
            System.out.println(">> TEST 2 PASSED: Valve re-opened cleanly after financial transaction reload.");
        } else {
            System.out.println(">> TEST 2 FAILED.");
        }
        System.out.println("====================================================");
    }
}

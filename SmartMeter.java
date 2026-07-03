// 1. The Main Core Class (Marked public, matches file name)
public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = true; 
    }

    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            this.valveOpen = true; 
        }
        return this.creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (!valveOpen || creditBalance <= 0) {
            return false;
        }

        double totalCost = litres * 50.0; 

        if (totalCost >= creditBalance) {
            this.creditBalance = 0.0;
            this.valveOpen = false; 
            return true; 
        } else {
            this.creditBalance -= totalCost;
            return true;
        }
    }

    // Getters
    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}

// 2. The Test Simulation Class (NOT public so it can live in this same file)
class SmartMeterTest {
    public static void main(String[] args) {
        System.out.println("====== STARTING AQUASMART METER BEHAVIOR TESTS ======\n");

        // Test 1: Simulating Credit Exhaustion
        System.out.println("--- Test 1: Simulating Credit Exhaustion ---");
        SmartMeter meter = new SmartMeter("KIS-KAL-001", 500.0); 
        System.out.println("Initial State -> Balance: UGX " + meter.getCreditBalance() + ", Valve Open: " + meter.isValveOpen());
        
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

        // Test 2: Simulating Token Recharge & Valve Recovery
        System.out.println("--- Test 2: Simulating Token Recharge & Valve Recovery ---");
        System.out.println("Action: Loading a fresh token voucher worth UGX 2,500...");
        meter.loadToken(2500.0);
        
        System.out.println("Post-Condition -> Balance: UGX " + meter.getCreditBalance() + ", Valve Open: " + meter.isValveOpen());
        
        if (meter.isValveOpen() && meter.getCreditBalance() == 2500.0) {
            System.out.println(">> TEST 2 PASSED: Valve re-opened cleanly after reload.");
        } else {
            System.out.println(">> TEST 2 FAILED.");
        }
        System.out.println("====================================================");
    }
}

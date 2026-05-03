//checking Banned Medicines 
class BatchSecure extends Thread {
    private String batchNum;

    public BatchSecure(String batchNum) {
        this.batchNum = batchNum;
    }

    public void run() {
        System.out.println("[Security Thread] Checking batch " + batchNum + " against PPB database...");

        if (batchNum.equals("BANNED99") || batchNum.equals("FAKE01")) {
            System.err.println(">> ALERT: Batch " + batchNum + " is RECALLED by PPB!");
        } else {
            System.out.println(">> Batch " + batchNum + " status: SECURE.");
        }
    }
}

//checking Expiry and Shelf Life
class ExpiryCheck extends Thread {
    private String expiryDate;

    public ExpiryCheck(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void run() {
        System.out.println("[Expiry Thread] Validating date format: " + expiryDate);

        //  checks if it's an old year (for demonstration)
        if (expiryDate.endsWith("2023") || expiryDate.endsWith("2024")) {
            System.err.println(">> ALERT: Medicine is expired or expiring very soon!");
        } else {
            System.out.println(">> Shelf life check: VALID.");
        }
    }
}

// Main System Class
public class BackgroundScanner {
    public static void main(String[] args) {
        System.out.println("--- PharmCheck Kenya: Verification Started ---");

        // Sample data that would come from your Regex/JDBC logic [cite: 16, 32]
        String inputBatch = "BANNED99";
        String inputExpiry = "12-12-2026";

        // Create the threads [cite: 25]
        BatchSecure security = new BatchSecure(inputBatch);
        ExpiryCheck expiryMeds = new ExpiryCheck(inputExpiry);

        // (Concurrent Execution)
        security.start();
        expiryMeds.start();

        // Wait for threads to complete to ensure output is displayed
        try {
            security.join();
            expiryMeds.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
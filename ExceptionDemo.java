import java.io.*;

public class ExceptionDemo {

    public static int tricky() {
        int x = 0;
        try {
            x = 1;
            return x;
        } finally {
            x = 2;
            return x;
        }
    }

    public static String risky(int x) {
        try {
            int result = 10 / x;
            System.out.println("Result: " + result);
            return "ok";
        } catch (ArithmeticException e) {
            System.out.println("Caught arithmetic!");
            return "caught";
        } finally {
            System.out.println("Finally!");
        }
    }

    public static void readFileSafely(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filePath);
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }

    private static double balance = 100000;

    public static void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Cannot withdraw UGX " + amount
              + ". Current balance is UGX " + balance
              + ". Shortfall: UGX " + (amount - balance));
        }
        balance -= amount;
        System.out.println("Withdrawn: UGX " + amount + " | Remaining: UGX " + balance);
    }

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   QN2 — Exceptions Demonstration           ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        System.out.println("── Part (a): tricky() ──");
        int result = tricky();
        System.out.println("tricky() returned: " + result);
        System.out.println();
        System.out.println("Explanation:");
        System.out.println("  The try block sets x = 1 and attempts 'return x'.");
        System.out.println("  However, the finally block ALWAYS executes before the");
        System.out.println("  method returns. The finally block sets x = 2 and executes");
        System.out.println("  its own 'return x', which OVERRIDES the try's return.");
        System.out.println("  Therefore, the value finally returned to the caller is 2.");
        System.out.println();

        System.out.println("── Part (b): risky(0) and risky(2) ──");
        System.out.println("Calling risky(0):");
        String r0 = risky(0);
        System.out.println("  Returned: \"" + r0 + "\"");
        System.out.println();
        System.out.println("Calling risky(2):");
        String r2 = risky(2);
        System.out.println("  Returned: \"" + r2 + "\"");
        System.out.println();
        System.out.println("Explanation:");
        System.out.println("  risky(0): 10/0 throws ArithmeticException → catch block");
        System.out.println("    prints \"Caught arithmetic!\", finally prints \"Finally!\",");
        System.out.println("    returns \"caught\".");
        System.out.println("  risky(2): 10/2 = 5 → try prints \"Result: 5\",");
        System.out.println("    finally prints \"Finally!\", returns \"ok\".");
        System.out.println();

        System.out.println("── Part (c): Custom InsufficientFundsException ──");
        System.out.println("Balance: UGX " + balance);
        try {
            withdraw(30000);
            withdraw(200000);
        } catch (InsufficientFundsException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
        }
        System.out.println();
        System.out.println("Checked vs Unchecked Exceptions:");
        System.out.println("  • Checked exceptions (e.g., IOException, InsufficientFundsException)");
        System.out.println("    MUST be declared in the method signature with 'throws' or caught");
        System.out.println("    in a try-catch. The compiler enforces this at compile time.");
        System.out.println("    They extend Exception (but not RuntimeException).");
        System.out.println("  • Unchecked exceptions (e.g., NullPointerException, ArithmeticException)");
        System.out.println("    do NOT need to be declared or caught. They extend RuntimeException.");
        System.out.println("    They represent programming errors that can occur anywhere.");
        System.out.println();

        System.out.println("── Part (d): try-with-resources ──");
        String testFile = "test_resource.txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(testFile))) {
            pw.println("Line 1: Hello from try-with-resources demo");
            pw.println("Line 2: The reader will be auto-closed");
            pw.println("Line 3: Even if an exception occurs");
        } catch (IOException e) {
            System.out.println("Could not create test file: " + e.getMessage());
        }
        System.out.println("Reading file using try-with-resources:");
        readFileSafely(testFile);
        System.out.println();
        System.out.println("Explanation:");
        System.out.println("  try-with-resources (Java 7+) automatically closes any");
        System.out.println("  resource that implements AutoCloseable when the try block");
        System.out.println("  exits, whether normally or via an exception. This eliminates");
        System.out.println("  the risk of resource leaks from forgetting close() in finally.");

        new File(testFile).delete();
    }
}

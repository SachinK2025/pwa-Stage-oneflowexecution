package demo.new_util;

import java.util.function.BooleanSupplier;

public class RetryUtils {

    private static final int MAX_RETRIES = 5;

    /**
     * Retry logic for a specific action.
     *
     * @param action The action to perform, implemented as a BooleanSupplier.
     * @param actionDescription A description of the action, for logging purposes.
     * @return True if the action was successful, otherwise throws an exception.
     */
    public static boolean retry(BooleanSupplier action, String actionDescription) {
        int attempt = 0;

        while (attempt < MAX_RETRIES) {
            try {
                System.out.printf("🔁 Attempt %d to %s...%n", attempt + 1, actionDescription);

                boolean success = action.getAsBoolean();
                if (success) {
                    System.out.printf("🎉 %s succeeded after %d attempt(s).%n", actionDescription, attempt + 1);
                    return true;
                } else {
                    System.out.printf("❌ %s failed on attempt %d%n", actionDescription, attempt + 1);
                }
            } catch (Throwable e) {
                System.err.printf("❌ Error on attempt %d: %s%n", attempt + 1, e.getMessage());
                e.printStackTrace();
            }

            attempt++;
        }

        System.err.printf("❗️Exceeded maximum retry attempts for %s.%n", actionDescription);
        throw new RuntimeException("Failed to complete action: " + actionDescription + " after " + MAX_RETRIES + " attempts.");
    }
}

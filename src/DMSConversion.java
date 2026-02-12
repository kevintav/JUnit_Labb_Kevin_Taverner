public class DMSConversion {
    private static final int MINUTES_PER_DEGREE = 60;
    private static final int SECONDS_PER_MINUTE = 60;
    // Seconds per minute TIMES minutes per degree = Seconds per degree
    private static final int SECONDS_PER_DEGREE = SECONDS_PER_MINUTE * MINUTES_PER_DEGREE;
    public static double dmsToDecimalSeconds(int degrees, int minutes, int seconds) {
        validateDMS(degrees, minutes, seconds);

        return degrees + (double) minutes / MINUTES_PER_DEGREE + (double) seconds / SECONDS_PER_DEGREE;
    }

    public static int[] decimalToDMS(double dd) {
        validateDecimal(dd);

        int deg = (int) dd;
        int min = (int) ((dd - deg) * MINUTES_PER_DEGREE);
        int sec = (int) Math.round((((dd - deg) * MINUTES_PER_DEGREE) - min) * SECONDS_PER_MINUTE);

        // Rollover
        if (sec == SECONDS_PER_MINUTE) {
            sec = 0;
            min++;
        }

        if (min == MINUTES_PER_DEGREE) {
            min = 0;
            deg++;
        }

        return new int[]{deg, min, sec};
    }

    public static void validateDMS(int d, int m, int s) {
        // Validate Degrees
        if (d < 0) {
            throw new IllegalArgumentException("Negative degree not allowed");
        }
        // Validate Minutes
        if (m < 0 || m > 59) {
            throw new IllegalArgumentException("Minutes value range must be 0-59");
        }
        // Validate Seconds
        if (s < 0 || s > 59) {
            throw new IllegalArgumentException("Seconds value range must be 0-59");
        }
    }

    public static void validateDecimal(double dd) {
        // Validate DecimalDegrees
        if (dd < 0) {
            throw new IllegalArgumentException("Decimal Degrees not allowed to be negative");
        }
    }
}

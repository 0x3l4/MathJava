public class MathSolver {

    // <editor-fold desc="Math utilities">
    public static byte abs(byte a) { return (byte) (a > 0 ? a : -a); }
    public static short abs(short a) { return (short)(a > 0 ? a : -a); }
    public static int abs(int a) { return a > 0 ? a : -a; }
    public static long abs(long a) { return a > 0 ? a : -a; }
    public static float abs(float a) { return a > 0 ? a : -a; }
    public static double abs(double a) { return a > 0 ? a : -a; }
    // </editor-fold>

    // AVERAGE
    public static double average(byte[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    public static double average(short[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    public static double average(int[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    public static double average(long[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    public static double average(float[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }

    public static double average(double[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }
    // END AVERAGE

    // SUM
    public static long sum(byte[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        byte sum = 0;

        for (byte number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static long sum(short[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        short sum = 0;

        for (short number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static long sum(int[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        long sum = 0;

        for (long number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static long sum(long[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        long sum = 0;

        for (long number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static float sum(float[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        float sum = 0;

        for (float number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static double sum(double[] numbers) {
        if (numbers == null) {
            throw new NullPointerException("numbers is null");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum;
    }
    // END SUM

    public static int pow() { ; }

    public static byte pow(byte a, byte b) { return a * a; }
    public static int square(int a) { return a * a; }
    public static int square(int a) { return a * a; }
    public static int square(int a) { return a * a; }
    public static int square(int a) { return a * a; }
    public static int square(int a) { return a * a; }



}

/**
 * Exercise (Chapter 1: Introduction to Java) — while loops and integer
 * arithmetic.
 *
 * Complete {@link #digitSum(int)} below using a while loop.
 *
 * Relevant reading: 1.8.3. while Loops (and 1.2. Variables and Types).
 */
public class DigitSum {

    public static void main(String[] args) {
        // Should print 15 (1 + 2 + 3 + 4 + 5) once digitSum is implemented.
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    /**
     * Returns the sum of the decimal digits of {@code n}. Negative numbers are
     * treated by their absolute value, so {@code digitSum(-123) == 6}.
     *
     * @param n any int
     * @return the sum of its decimal digits
     */
    public static int digitSum(int n) {
        // TODO: complete

        n = Math.abs(n);

        String str_int = String.valueOf(n);

        int sum = 0;
        int currDigit = 0;

        while (currDigit < str_int.length() ) {
            // System.out.println(currDigit);
            System.out.println(str_int.toCharArray()[currDigit]);

            sum += Character.getNumericValue(str_int.toCharArray()[currDigit]);

            currDigit += 1;
        }

//        for (char digit : str_int.toCharArray()) {
//            System.out.println(digit);
//            sum += (int) digit;
//        }

        return sum;
    }
}

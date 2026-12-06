/*
 * Name: Kelly Eseme
 * Date: 12/06/2026
 * Assignment: Module 1 - Integer vs. Floating-Point Numbers (CSD-320)
 *
 * Purpose: Display the same series calculated with floating-point numbers
 *          and with integers to show how the data type changes the result.
 */
public class IntegerVsFloatingPoint {

    public static void main(String[] args) {

        // Floating-point version: every number is a double, so "/" keeps the decimals.
        double floatingPointResult = 4 * (1.0 - 1.0 / 3.0 + 1.0 / 5.0 - 1.0 / 7.0
                + 1.0 / 9.0 - 1.0 / 11.0 + 1.0 / 13.0);

        // Integer version: every number is an int, so "/" throws away the remainder.
        // 1/3, 1/5, 1/7 ... all become 0.
        int integerResult = 4 * (1 - 1 / 3 + 1 / 5 - 1 / 7 + 1 / 9 - 1 / 11 + 1 / 13);

        System.out.println("4 x ( 1.0 - 1.0 / 3.0 + 1.0 / 5.0 - 1.0 / 7.0 + 1.0 / 9.0 - 1.0 / 11.0 + 1.0 / 13.0 ) = "
                + floatingPointResult);
        System.out.println("4 x ( 1 - 1 / 3 + 1 / 5 - 1 / 7 + 1 / 9 - 1 / 11 + 1 / 13 ) = "
                + integerResult);

        /*
         * Discussion:
         * The two outputs differ because of integer division. In Java, dividing an int by
         * an int gives an int, so the fractional part is dropped: 1 / 3 is 0, not 0.3333.
         * Every fraction in the integer version becomes 0, which leaves 4 x 1 = 4.
         * In the floating-point version each division keeps its decimal value, so the sum
         * is about 0.8209 and the result is about 3.2837.
         *
         * Which is best? The floating-point version. The series is the Leibniz series for
         * pi (4 x (1 - 1/3 + 1/5 - ...)), and the correct result is a value near pi. The
         * floating-point answer is the only one that moves toward pi; the integer answer
         * of 4 is just a rounding error. Doubles are not perfectly exact, but they are
         * accurate enough here, and more terms would bring the result closer to pi.
         */
    }
}
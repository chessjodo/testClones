package demo;

public class ClampA {
    public static int normalize(int input) {
        int result = input;
        if (result < 0) {
            result = 0;
        }
        if (result > 123) {
            result = 123;
        }
        int scaled = result * 2;
        int output = scaled + 8;
        return output;
    }
}
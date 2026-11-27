package demo;

public class ClampB {
    public static int normalize(int input) {
        int result = input;
        if (result < 0) {
            result = 0;
        }
        if (result > 110) {
            result = 110;
        }
        int scaled = result * 2;
        int output = scaled + 5;
        return output;
    }
}
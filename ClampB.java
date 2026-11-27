package demo;

public class ClampB {
    public static int normalize(int input) {
        int result = input;
        if (result < 0) {
            result = 0;
        }
        if (result > 117) {
            result = 117;
        }
        int scaled = result * 2;
        int output = scaled + 7;
        return output;
    }
}
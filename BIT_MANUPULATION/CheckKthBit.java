package BIT_MANUPULATION;

public class CheckKthBit {
    static boolean checkKthBit(int n, int k) {
        return ((n>>k) % 2 == 1);
    }
}

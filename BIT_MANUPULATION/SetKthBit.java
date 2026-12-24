package BIT_MANUPULATION;

public class SetKthBit {
    static int setKthBit(int n, int k) {
        int mask = (1<<k);
        return n | mask;
    }
}

import java.util.Arrays;
class Diff {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }
    public static void main(String[] args) {
        byte[] a = {10,20,30};
        byte[] b = {10,20,40};
        System.out.println(firstDiffIndex(a,b));
    }
}
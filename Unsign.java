import java.util.Arrays;
class Unsign {
    static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left,right);
    }
    public static void main(String[] args) {
        byte[] a = {(byte)200};
        byte[] b = {(byte)50};
        byte[] c = {(byte)127};
        assert compareUnsignedHeaders(a,b) > 0;
        assert compareUnsignedHeaders(a,c) > 0;
        System.out.println("Tests passed");
    }
}
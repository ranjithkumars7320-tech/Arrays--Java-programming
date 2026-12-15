import java.util.Arrays;
class Deep {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a,b);
    }
    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] a = {{"Ram",20}, {"Sam",30}};
        Object[][] b = {{"Ram",20}, {"Sam",30}};
        System.out.println(areSheetsEqual(a,b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}
import java.util.*;
class Fixed {
    static List<String> resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster,defaultRole);
        return Arrays.asList(roster);
    }
    public static void main(String[] args) {
        String[] roster = {"A","B","C"};
        List<String> list = resetShiftRoster(roster,"OPEN");
        list.set(1,"MANAGER");
        System.out.println(Arrays.toString(roster));
        try {
            list.add("NEW");
        } catch(UnsupportedOperationException e) {
            System.out.println("Add not allowed");
        }
    }
}
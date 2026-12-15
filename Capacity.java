import java.util.Arrays;
class Capacity {
    static Event[] growQueue(Event[] current, int newCapacity) {
        if(newCapacity < current.length)
            throw new IllegalArgumentException();
        return Arrays.copyOf(current,newCapacity);
    }
    public static void main(String[] args) {
        Event[] events = new Event[2];
        Event[] bigger = growQueue(events,5);
        System.out.println(bigger.length);
    }
}
class Event {}
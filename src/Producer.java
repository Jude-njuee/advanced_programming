
public interface Producer {
    String produce();

    default void report() {
        System.out.println("Produced: " + produce());
    }
}

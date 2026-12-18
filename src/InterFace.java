// Interface
public interface InterFace {
    String produce();

    default void report() {
        System.out.println("Produced: " + produce());
    }
}

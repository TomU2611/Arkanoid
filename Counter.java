//206594053 Tom Uklein
package gameMechanichs;

/**
 * The type Counter.
 */
public class Counter {
    private static final int ZERO = 0;
    private int counter;

    /**
     * Creates a new Counter instance.
     */
    public Counter() {
        this.counter = ZERO;
    }

    /**
     * Increases the counter by the specified number.
     *
     * @param number the number to increase the counter by
     */
    public void increase(int number) {
        this.counter += number;
    }

    /**
     * Decreases the counter by the specified number.
     *
     * @param number the number to decrease the counter by
     */
    public void decrease(int number) {
        this.counter -= number;
        if (this.counter < ZERO) {
            this.counter = ZERO;
        }
    }

    /**
     * Returns the current value of the counter.
     *
     * @return the current value of the counter
     */
    public int getValue() {
        return this.counter;
    }
}

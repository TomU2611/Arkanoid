//206594053 Tom Uklein
package interfaces;


/**
 * The interface HitNotifier represents an object that can
 * notify listeners of hit events.
 */
public interface HitNotifier {
    /**
     * Adds a hit listener to the notifier.
     *
     * @param hl the hit listener to be added
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a hit listener from the notifier.
     *
     * @param hl the hit listener to be removed
     */
    void removeHitListener(HitListener hl);
}

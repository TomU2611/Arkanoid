//206594053 Tom Uklein
package gamePlay.MiscAnimations.ActivativeAnimations;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import interfaces.Animation;

import java.awt.Color;

/**
 * The type Key press stoppable animation.
 */
public class KeyPressStoppableAnimation implements Animation {
    private final KeyboardSensor keyboard;
    private final Animation animation;
    private final String key;
    private boolean stop;


    /**
     * Instantiates a new Key press stoppable animation.
     *
     * @param sensor    the KeyboardSensor
     * @param key       the key for activation
     * @param animation the animation to run
     */
    public KeyPressStoppableAnimation(KeyboardSensor sensor, String key, Animation animation) {
        this.keyboard = sensor;
        this.animation = animation;
        this.key = key;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        d.setColor(Color.WHITE);
        d.fillRectangle(0, 0, 800, 600);
        d.setColor(Color.BLACK);
        animation.doOneFrame(d);
        if (this.keyboard.isPressed(key)) {
            this.stop = true;
        }
    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
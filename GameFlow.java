//206594053 Tom Uklein
package gamePlay;

import biuoop.GUI;
import biuoop.KeyboardSensor;
import gameMechanichs.Counter;
import gamePlay.MiscAnimations.ActivativeAnimations.GameOver;
import gamePlay.MiscAnimations.ActivativeAnimations.KeyPressStoppableAnimation;
import gamePlay.MiscAnimations.ActivativeAnimations.YouWin;
import interfaces.LevelInformation;

import java.util.List;

/**
 * The GameFlow class is responsible for managing the flow of the game and running levels.
 */
public class GameFlow {

    private final AnimationRunner animationRunner;
    private final KeyboardSensor keyboardSensor;
    private final Counter score;
    private final GUI gui;

    /**
     * Instantiates a new GameFlow object.
     *
     * @param animationRunner The animation runner.
     * @param keyboardSensor  The keyboard sensor.
     * @param gui             The GUI object.
     */
    public GameFlow(AnimationRunner animationRunner, KeyboardSensor keyboardSensor, GUI gui) {
        this.animationRunner = animationRunner;
        this.keyboardSensor = keyboardSensor;
        this.score = new Counter();
        this.gui = gui;
    }

    /**
     * Runs the specified levels.
     *
     * @param levels The levels to run.
     */
    public void runLevels(List<LevelInformation> levels) {
        for (LevelInformation levelInfo : levels) {

            GameLevel level = new GameLevel(levelInfo, this.keyboardSensor, this.animationRunner, this.gui, this.score);

            level.initialize();

            while (level.hasBlocks() && level.hasBalls()) {
                level.run();
            }

            if (!level.hasBalls()) {
                //prints endgame for losing
                this.animationRunner.run(new KeyPressStoppableAnimation(this.keyboardSensor, KeyboardSensor.SPACE_KEY,
                        new GameOver(this.score)));
                this.gui.close();
                return;
            }

        }
        //prints endgame for winning
        this.animationRunner.run(new KeyPressStoppableAnimation(this.keyboardSensor, KeyboardSensor.SPACE_KEY,
                new YouWin(this.score)));
        this.gui.close();
    }


}

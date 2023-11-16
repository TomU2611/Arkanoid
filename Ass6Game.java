// 206594053 Tom Uklein

import biuoop.DialogManager;
import biuoop.GUI;
import gamePlay.AnimationRunner;
import gamePlay.GameLevels.DirectHitLevel.DirectHit;
import gamePlay.GameFlow;
import gamePlay.GameLevels.GreenLevel.Green;
import gamePlay.GameLevels.Rows.Rows;
import gamePlay.GameLevels.WideEasyLevel.WideEasy;
import interfaces.LevelInformation;


import java.util.ArrayList;
import java.util.List;

/**
 * The type Ass 5 game.
 */
public class Ass6Game {
    private static final int GUI_WIDTH = 800;
    private static final int GUI_HEIGHT = 600;


    /**
     * The entry point of application.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        GUI gui = new GUI("gamePlay.Game", GUI_WIDTH, GUI_HEIGHT);
        DialogManager dialog = gui.getDialogManager();
        String[] userAnswer = dialog.showQuestionDialog("", "Enter Levels 1 - 4 To Play: (Example: 2 4 1 3)", "").split(" ");
        List<LevelInformation> levels = insertLevels(userAnswer);
        biuoop.KeyboardSensor keyboard = gui.getKeyboardSensor();
        AnimationRunner runner = new AnimationRunner(gui, 60);
        GameFlow game = new GameFlow(runner, keyboard, gui);
        game.runLevels(levels);

    }

    /**
     * Insert levels list.
     *
     * @param args the args
     * @return the list
     */
    public static List<LevelInformation> insertLevels(String[] args) {
        List<LevelInformation> levels = new ArrayList<>();
        if (args.length != 0) {
            for (int i = 0; i < args.length; i++) {
                int level;
                try {
                    level = Integer.parseInt(args[i]);
                } catch (Exception e) {
                    level = 0;
                }
                if (getLevel(level) == null) {
                    continue;
                }
                levels.add(getLevel(level));
            }
            if (levels.size() > 0) {
                return levels;
            }
        }

        levels.add(getLevel(2));
        levels.add(getLevel(4));
        levels.add(getLevel(3));

        return levels;
    }

    /**
     * Gets level.
     *
     * @param level the level
     * @return the level
     */
    public static LevelInformation getLevel(int level) {
        return switch (level) {
            case 1 -> new DirectHit();
            case 2 -> new WideEasy();
            case 3 -> new Green();
            case 4 -> new Rows();
            default -> null;
        };
    }

}

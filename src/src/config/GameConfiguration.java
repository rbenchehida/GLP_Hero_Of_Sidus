package config;

public class GameConfiguration {

    public static final int MENU_STATE = 0;
    public static final int PLAYING_STATE = 1;
    public static final int PAUSED_STATE = 2;
    public static final int DIALOGUE_STATE = 3;
    public static final int GAMEOVER_STATE = 4;
    public static final int SHOP_STATE = 5;
    public static final int INVENTORY_STATE = 6;
    public static final int VICTORY_STATE = 7;

    public static final int BLOCK_SIZE = 32;

    public static final int WINDOW_WIDTH = 960;
    public static final int WINDOW_HEIGHT = 640;

    public static final int LINE_COUNT = WINDOW_HEIGHT / BLOCK_SIZE;
    public static final int COLUMN_COUNT = WINDOW_WIDTH / BLOCK_SIZE;

    public static final float GLISSEMENT_VITESSE = 0.15f;

    public static final int FPS = 60;
    public static final int UPS = FPS / 3;

    public static final int GAME_SPEED = 1000 / FPS;

    public static final int HERO_MOVE_DELAY = 3;
    public static final int HERO_SPELL_DELAY = 10;
    public static final int HERO_ATTACK_DELAY = 8;
}

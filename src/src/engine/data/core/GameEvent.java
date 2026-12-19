package engine.data.core;

public class GameEvent {
    private String message;
    private String type; // "XP", "LEVELUP", "QUEST"

    public GameEvent(String message, String type) {
        this.message = message;
        this.type = type;
    }

    public String getMessage() { return message; }
    public String getType() { return type; }
}
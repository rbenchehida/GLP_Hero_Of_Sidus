package gui.render;

public class UIMessage {
    private String text;
    private String type;
    private int lifeTime = 60;

    public UIMessage(String text, String type) {
        this.text = text;
        this.type = type;
    }

    public String getText() { return text; }
    public String getType() { return type; }
}
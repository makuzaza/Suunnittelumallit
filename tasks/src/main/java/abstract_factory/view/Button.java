package abstract_factory.view;

public abstract class Button {
    protected String text;
    public Button(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public abstract void display();
}

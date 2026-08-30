package abstract_factory.view;

public abstract class Checkbox {
    protected String text;
    public Checkbox(String text) {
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

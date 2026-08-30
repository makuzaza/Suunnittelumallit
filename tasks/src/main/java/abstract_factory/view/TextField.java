package abstract_factory.view;

public abstract class TextField {
    protected String text;
    public TextField(String text) {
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

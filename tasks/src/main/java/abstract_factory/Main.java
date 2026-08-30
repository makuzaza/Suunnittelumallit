package abstract_factory;

import abstract_factory.view.*;

public class Main {
    public static void main(String[] args) {

        UIFactory factory = new AFactory(); // or new BFactory()

        Button btn = factory.createButton("OK");
        TextField tf = factory.createTextField("Name");
        Checkbox cb = factory.createCheckbox("Accept");

        btn.display();
        tf.display();
        cb.display();

        System.out.println("\nUpdating text...\n");

        btn.setText("Updated OK");
        tf.setText("Updated Name");
        cb.setText("Updated Accept");

        btn.display();
        tf.display();
        cb.display();
    }
}

import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame {
    Button b1, b2, b3;

    MyFrame() {
        b1 = new Button("Red");
        b2 = new Button("Green");
        b3 = new Button("Blue");
        b1.setBackground(Color.RED);
        b2.setBackground(Color.GREEN);
        b3.setBackground(Color.BLUE);
        add(b1);
        add(b2);
        add(b3);

    }
}

class ButtonDemo {
    public static void main(String arg[]) {
        MyFrame f = new MyFrame();
        f.setSize(400, 400);
        f.setTitle("Event Handling Programs...");
        f.setLayout(new FlowLayout()); // Set the layout manager here
        f.setVisible(true);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}

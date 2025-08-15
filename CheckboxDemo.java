
import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame {
    Checkbox m, f, t;
    CheckboxGroup cbg;

    MyFrame() {
        cbg = new CheckboxGroup();
        m = new Checkbox("Male", false, cbg);
        f = new Checkbox("Female", false, cbg);
        t = new Checkbox("Transzender", false, cbg);
        cbg.setSelectedCheckbox(f);
        add(m);
        add(f);
        add(t);
    }
}

class CheckboxDemo {
    public static void main(String arg[]) {
        MyFrame f = new MyFrame();
        f.setSize(400, 400);
        f.setTitle("Event Handling Programs...");
        f.setVisible(true);
        f.setLayout(new FlowLayout());
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
}
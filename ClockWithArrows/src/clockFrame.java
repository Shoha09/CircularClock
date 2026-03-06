import javax.swing.*;

public class clockFrame extends JFrame {

    clockFrame() {
        this.add(new clockPanel());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("clock with Arrows");
        this.setVisible(true);
        this.pack();
    }
}

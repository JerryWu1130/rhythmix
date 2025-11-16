import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Title{

    private JFrame frame;
    
    public Title (JFrame frame){
        this.frame = frame;
        setUpTitlePanel();
    }

    private void setUpTitlePanel() {
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        // Title
        JLabel title = new JLabel("Rhythmix");
        title.setFont(new Font("Title", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        // mini text
        JLabel miniText = new JLabel("The new age of music");
        miniText.setFont(new Font("miniText", Font.PLAIN, 12));
        miniText.setAlignmentX(Component.CENTER_ALIGNMENT);

        // add to panel
        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(miniText);
        textPanel.setBounds(0, (frame.getHeight()/4)-75, frame.getWidth(), 50);
        frame.add(textPanel);

        // listener for screenresize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                textPanel.setBounds(0, (frame.getHeight()/4)-75, frame.getWidth(), 50);
                frame.revalidate();
                frame.repaint();
            }
        });

    }
}

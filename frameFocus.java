import javax.swing.*;
import java.awt.event.*;

public class frameFocus {
    
    public frameFocus(JFrame frame) {
        // frame focus on click
        frame.setFocusable(true);
        frame.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                frame.requestFocusInWindow();
            }
        });
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Description {

    private JFrame frame;

    public Description (JFrame frame, String page, String detail){
        this.frame = frame;
        setUpDescriptionPanel(page, detail);
    }

    private void setUpDescriptionPanel(String page, String detail) {
        JPanel desPanel = new JPanel();
        desPanel.setLayout(new BoxLayout(desPanel, BoxLayout.Y_AXIS));

        //page name
        JLabel pageLabel = new JLabel(page);
        pageLabel.setFont(new Font("page", Font.BOLD,16));
        pageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        // detail
        JLabel detailLabel = new JLabel(detail);
        detailLabel.setFont(new Font("detail", Font.PLAIN,12));
        detailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // add to panel
        desPanel.add(pageLabel);
        desPanel.add(Box.createVerticalStrut(5));
        desPanel.add(detailLabel);

        // position
        desPanel.setBounds(0, (frame.getHeight()*3)/8-50, frame.getWidth(), 50);
        frame.add(desPanel);

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                desPanel.setBounds(0, (frame.getHeight()*3)/8-50, frame.getWidth(), 50);
                frame.revalidate();
                frame.repaint();
            }
        });
    }
}

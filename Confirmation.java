import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Confirmation {

    private static final int FRAME_WIDTH = 360;
    private static final int FRAME_HEIGHT = 700;
    private static String verificationCode = "";
    private static String userEmail = "";

    public static void main(String[] args) {
        // Store the verification code and email passed from ForgotPassword
        if (args.length > 0) {
            verificationCode = args[0];
        }
        if (args.length > 1) {
            userEmail = args[1];
        }
        // main frame setup
        JFrame frame = new JFrame("Verification");
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 

        new frameFocus(frame);

        // all components
        new Title(frame);
        new Description(frame, "Confirmation Code", "Check your email for 6 digit confirmation code");
        inputAndButton(frame);
        backButton(frame);

        // visibility
        frame.setVisible(true);

    }

    private static void inputAndButton(JFrame frame){
        JPanel input = new JPanel();
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
        int boxSize = (frame.getWidth()*3)/4;

        // confirmation code
        JTextField code = new JTextField(20);
        code.setMaximumSize(new Dimension(boxSize, 30));
        code.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(code, "Confirmation Code");

        // continue button
        JButton button = new JButton("Continue");
        button.setMaximumSize(new Dimension(boxSize, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        input.add(code);
        input.add(Box.createVerticalStrut(5));
        input.add(button);
        input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth()+(boxSize/75), 100);
        frame.add(input);

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int newBoxSize = (frame.getWidth()*3)/4;
                input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth()+(newBoxSize/75), 100);
                frame.revalidate();
                frame.repaint();
            }
        });
        // when continue button clicked
        button.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                String codeInput = code.getText().trim();
                
                if (codeInput.isEmpty() || codeInput.equals("Confirmation Code")) {
                    JOptionPane.showMessageDialog(null, "Please enter the confirmation code", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (codeInput.equalsIgnoreCase(verificationCode)) {
                    JOptionPane.showMessageDialog(null, "Code verified successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    ChangePassword.main(new String[]{userEmail});
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid confirmation code. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // back to login button
    private static void backButton(JFrame frame){
        JLabel backButton = new JLabel("← Back");
        backButton.setFont(new Font("Back", Font.PLAIN, 12));
        backButton.setBounds(10, frame.getHeight()*7/8, 120, 25);
        frame.add(backButton);

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                backButton.setBounds(10, frame.getHeight()*7/8, 120, 25);
                frame.revalidate();
                frame.repaint();
            }
        });
        // listener for back button click
        backButton.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                frame.dispose();
                // switch to login screen
                ForgotPassword.main(new String[]{});
            }
        });
    }

}
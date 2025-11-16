import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ChangePassword {

    private static final int FRAME_WIDTH = 360;
    private static final int FRAME_HEIGHT = 700;
    private static String userEmail = "";

    public static void main(String[] args) {
        // Store the email passed from previous screen
        if (args.length > 0) {
            userEmail = args[0];
        }
        // main frame setup
        JFrame frame = new JFrame("Login Screen");
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 
        new frameFocus(frame);

        // all components
        new Title(frame);
        new Description(frame, "Change Your Password", "Enter your new password to reset your password");
        inputAndButton(frame);
        backButton(frame);

        // visibility
        frame.setVisible(true);

    }

    private static void inputAndButton(JFrame frame){
        JPanel input = new JPanel();
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));
        int boxSize = (frame.getWidth()*3)/4;

        // password
        JPasswordField pass = new JPasswordField(20);
        pass.setMaximumSize(new Dimension(boxSize, 30));
        pass.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(pass, "New password");

        // re-enter password
        JPasswordField confirm = new JPasswordField(20);
        confirm.setMaximumSize(new Dimension(boxSize, 30));
        confirm.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(confirm, "Re-enter password");

        // button
        JButton button = new JButton("Change Password");
        button.setMaximumSize(new Dimension(boxSize, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        input.add(pass);
        input.add(Box.createVerticalStrut(5));
        input.add(confirm);
        input.add(Box.createVerticalStrut(5));
        input.add(button);
        input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth(), 100);
        frame.add(input);

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int newBoxSize = (frame.getWidth()*3)/4;
                pass.setMaximumSize(new Dimension(newBoxSize, 30));
                confirm.setMaximumSize(new Dimension(newBoxSize, 30));
                button.setMaximumSize(new Dimension(newBoxSize, 30));
                input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth(), 100);
                frame.revalidate();
                frame.repaint();
            }
        });
        // when continue button clicked
        button.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (validateAndChangePassword(pass, confirm)) {
                    JOptionPane.showMessageDialog(null, "Password changed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    Login.main(new String[]{});
                }
            }
        });
    }

    // back to login button
    private static void backButton(JFrame frame){
        JLabel backButton = new JLabel("← Back to Login");
        backButton.setFont(new Font("Back to login", Font.PLAIN, 12));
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
                Login.main(new String[]{});
            }
        });
    }

    // Validate and change password
    private static boolean validateAndChangePassword(JPasswordField pass, JPasswordField confirm) {
        String newPassword = new String(pass.getPassword());
        String confirmPassword = new String(confirm.getPassword());

        // Check if fields are empty or contain placeholder text
        if (newPassword.isEmpty() || newPassword.equals("New password")) {
            JOptionPane.showMessageDialog(null, "Please enter a new password", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (confirmPassword.isEmpty() || confirmPassword.equals("Re-enter password")) {
            JOptionPane.showMessageDialog(null, "Please confirm your password", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Check if passwords match
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(null, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Check password strength (minimum 8 characters)
        if (newPassword.length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 characters long", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Update password in database
        return updatePasswordInDatabase(userEmail, newPassword);
    }

    // Update password in database.txt
    private static boolean updatePasswordInDatabase(String email, String newPassword) {
        try {
            File dbFile = new File("database.txt");
            if (!dbFile.exists()) {
                JOptionPane.showMessageDialog(null, "Database file not found", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Read all lines
            List<String> lines = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new FileReader(dbFile));
            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 2 && parts[0].equalsIgnoreCase(email)) {
                    // Update password for matching email
                    lines.add(parts[0] + "|" + newPassword + (parts.length > 2 ? "|" + parts[2] : ""));
                    found = true;
                } else {
                    lines.add(line);
                }
            }
            reader.close();

            if (!found) {
                JOptionPane.showMessageDialog(null, "Email not found in database", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Write updated content back to file
            FileWriter writer = new FileWriter(dbFile);
            for (String l : lines) {
                writer.write(l + "\n");
            }
            writer.close();

            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error updating password: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }

}
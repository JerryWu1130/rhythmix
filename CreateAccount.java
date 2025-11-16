import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CreateAccount {

    private static final int FRAME_WIDTH = 360;
    private static final int FRAME_HEIGHT = 700;

    public static void main(String[] args) {
        // main frame setup
        JFrame frame = new JFrame("Login Screen");
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 
        new frameFocus(frame);

        // all components
        new Title(frame);
        new Description(frame, "Create Your Account", "Enter your email & password to sign up for this app");
        inputAndButton(frame);
        backButton(frame);

        // visibility
        frame.setVisible(true);

    }

    private static void inputAndButton(JFrame frame){
        JPanel input = new JPanel();
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));

        int boxSize = (frame.getWidth()*3)/4;

        // email
        JTextField email = new JTextField(20);
        email.setMaximumSize(new Dimension(boxSize, 30));
        email.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(email, "email@domain.com");

        // password
        JPasswordField pass = new JPasswordField(20);
        pass.setMaximumSize(new Dimension(boxSize, 30));
        pass.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(pass, "Password");

        // confirm password
        JPasswordField confirm = new JPasswordField(20);
        confirm.setMaximumSize(new Dimension(boxSize, 30));
        confirm.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(confirm, "Confirm Password");

        // button
        JButton button = new JButton("Create Account");
        button.setMaximumSize(new Dimension(boxSize, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        input.add(email);
        input.add(Box.createVerticalStrut(5));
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
                input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth(), 150);
                frame.revalidate();
                frame.repaint();
            }
        });
        // when continue button clicked
        button.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (validateAndGetUserInput(email, pass, confirm)) {
                    frame.dispose();
                    // switch to forgot password screen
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
    // retrieve and validate user input
    private static boolean validateAndGetUserInput(JTextField email, JPasswordField pass, JPasswordField confirm) {
        // retrieve input values
        String emailIn = email.getText().trim();
        String passIn = new String(pass.getPassword());
        String confirmIn = new String(confirm.getPassword());
    
        // check for empty fields
        if (emailIn.equals("email@domain.com")) {
            JOptionPane.showMessageDialog(null, "Please enter an email", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (passIn.equals("Password")) {
            JOptionPane.showMessageDialog(null, "Please enter a password", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (confirmIn.equals("Confirm Password")) {
            JOptionPane.showMessageDialog(null, "Please confirm your password", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        // Validate information
        if (!emailIn.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(null, "Please enter a valid email format", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!passIn.equals(confirmIn)) {
            JOptionPane.showMessageDialog(null, "Passwords do not match", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (passIn.length() < 8) {
            JOptionPane.showMessageDialog(null, "Password must be at least 8 characters long", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if(emailExists(emailIn)) {
            JOptionPane.showMessageDialog(null, "Email already exists", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    
        // success message & save user data
        JOptionPane.showMessageDialog(null, "Account created successfully!\nEmail: " + emailIn, "Success", JOptionPane.INFORMATION_MESSAGE);
        saveUserToDatabase(emailIn, passIn);
        return true;
    }

    // save user data to database
    private static void saveUserToDatabase(String email, String password) {
        try {
            File dbFile = new File("database.txt");
            FileWriter writer = new FileWriter(dbFile, true); 
            writer.write(email + "|" + password + "\n");
            writer.close();        
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving user data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    //check if email exists in the database
    //return true if email exists, false otherwise
    private static boolean emailExists(String email) {
        try {
            File dbFile = new File("database.txt");        
            BufferedReader reader = new BufferedReader(new FileReader(dbFile));
            String line;
        
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 1) {
                    String storedEmail = parts[0];
                    if (storedEmail.equals(email)) {
                        reader.close();
                        return true; 
                    }
                }
            }
            reader.close();
            return false; 
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Login {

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
        new Description(frame, "Sign in", "Enter your email & password to sign in for this app");
        inputAndButton(frame);
        forgotPasswordButton(frame);
        registerButton(frame);

        // visibility
        frame.setVisible(true);
    }

    // email & password & signin button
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

        // sign in button
        JButton signInButton = new JButton("Sign In");
        signInButton.setMaximumSize(new Dimension(boxSize, 30));
        signInButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // add to panel
        input.add(email);
        input.add(Box.createVerticalStrut(5));
        input.add(pass);
        input.add(Box.createVerticalStrut(5));
        input.add(signInButton);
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

        // when SignIn button clicked
        signInButton.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (validateLogin(email, pass)) {
                    frame.dispose();
                }
            }
        });
    }



    // Forgot password button
    private static void forgotPasswordButton(JFrame frame){
        JLabel forgotPassword = new JLabel("Forgot Password?");
        forgotPassword.setFont(new Font("forgotPassword", Font.BOLD, 12));
        forgotPassword.setHorizontalAlignment(SwingConstants.CENTER);
        forgotPassword.setBounds(0, (frame.getHeight()*3)/8 + 100, frame.getWidth(), 30);
        //add to frame
        frame.add(forgotPassword);

        // when forgot password clicked
        forgotPassword.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                frame.dispose();
                // switch to forgot password screen
                ForgotPassword.main(new String[]{});
            }
        });

       // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                forgotPassword.setBounds(0, (frame.getHeight()*3)/8 + 100, frame.getWidth(), 30);
                frame.revalidate();
                frame.repaint();
            }
        });

    }

    //register button
    private static void registerButton(JFrame frame){
        JPanel register = new JPanel();
        JLabel text = new JLabel("Don't have an account? ");
        text.setFont(new Font("text", Font.PLAIN, 12));
        text.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel registerLink = new JLabel("Register here");
        registerLink.setFont(new Font("registerLink", Font.BOLD, 12));
        registerLink.setHorizontalAlignment(SwingConstants.CENTER);

        register.add(text);
        register.add(Box.createHorizontalStrut(-10));
        register.add(registerLink);

        register.setBounds(0, (frame.getHeight()*3)/8 + 140, frame.getWidth(), 30);
        frame.add(register);

        // when register clicked
        registerLink.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                frame.dispose();
                // switch to register screen
                CreateAccount.main(new String[]{});
            }
        });

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                register.setBounds(0, (frame.getHeight()*3)/8 + 140, frame.getWidth(), 30);
                frame.revalidate();
                frame.repaint();
            }
        });
    }

    // validate login input
    private static boolean validateLogin(JTextField email, JPasswordField password) {
        String emailInput = email.getText().trim();
        String passwordInput = new String(password.getPassword());

        // checks for empty fields
        if (emailInput.equals("email@domain.com")) {
            JOptionPane.showMessageDialog(null, "Missing email address", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (passwordInput.equals("Password")) {
            JOptionPane.showMessageDialog(null, "Missing password", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (!emailInput.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(null, "Invalid email format", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // validate information
        try {
            File dbFile = new File("database.txt");
            BufferedReader reader = new BufferedReader(new FileReader(dbFile));
            String line;
            boolean found = false;

            // find user info
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    String storedEmail = parts[0];
                    String storedPassword = parts[1];

                    if (storedEmail.equals(emailInput)) {
                        found = true;
                        if (storedPassword.equals(passwordInput)) {
                            reader.close();
                            return true;
                        } else {
                            reader.close();
                            JOptionPane.showMessageDialog(null, "Incorrect password", "Error", JOptionPane.ERROR_MESSAGE);
                            return false;
                        }
                    }
                }
            }
            reader.close();
            if (!found)
                JOptionPane.showMessageDialog(null, "Email not found, please create an account.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
}
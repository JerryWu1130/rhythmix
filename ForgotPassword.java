import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*; 
import java.util.*; 
import javax.mail.*; 
import javax.mail.internet.*;

public class ForgotPassword {
    
    private static final int FRAME_WIDTH = 360;
    private static final int FRAME_HEIGHT = 700;
    private static String generatedCode = "";

    public static void main(String[] args) {
        // main frame setup
        JFrame frame = new JFrame("Forgot Password");
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 

        new frameFocus(frame);

        // all components
        new Title(frame);
        new Description(frame, "Forgot Password", "Enter your email to reset your password");
        inputAndButton(frame);
        backButton(frame);

        // visibility
        frame.setVisible(true);
    }

    // email textbox & continue button
    private static void inputAndButton(JFrame frame){
        JPanel input = new JPanel();
        input.setLayout(new BoxLayout(input, BoxLayout.Y_AXIS));

        int boxSize = (frame.getWidth()*3)/4;

        // email
        JTextField email = new JTextField(20);
        email.setMaximumSize(new Dimension(boxSize, 30));
        email.setAlignmentX(Component.CENTER_ALIGNMENT);
        new placeHolder(email, "email@domain.com");

        // continue button
        JButton button = new JButton("Continue");
        button.setMaximumSize(new Dimension(boxSize, 30));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        input.add(email);
        input.add(Box.createVerticalStrut(5));
        input.add(button);
        input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth()+(boxSize/50), 100);
        frame.add(input);

        // listener for screen resize adjustment
        frame.addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int newBoxSize = (frame.getWidth()*3)/4;
                input.setBounds(0, (frame.getHeight()*3)/8, frame.getWidth()+(newBoxSize/50), 100);
                frame.revalidate();
                frame.repaint();
            }
        });
        // when continue button clicked
        button.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                String emailInput = email.getText().trim();
                
                //check email
                if (emailInput.isEmpty() || emailInput.equals("email@domain.com")) {
                    JOptionPane.showMessageDialog(null, "Please enter your email address", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!emailInput.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid email format", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!emailExists(emailInput)) {
                    JOptionPane.showMessageDialog(null, "Email not found. Please create an account.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (sendVerificationEmail(emailInput)) {
                    JOptionPane.showMessageDialog(null, "Verification code sent to " + emailInput, "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    Confirmation.main(new String[]{generatedCode, emailInput});
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to send email. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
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

    // Check if email exists in database
    private static boolean emailExists(String email) {
        try {
            File dbFile = new File("database.txt");
            if (!dbFile.exists()) return false;
            BufferedReader reader = new BufferedReader(new FileReader(dbFile));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.split("\\|")[0].equalsIgnoreCase(email)) {
                    reader.close();
                    return true;
                }
            }
            reader.close();
            return false;
        } catch (IOException e) {
            return false;
        }
    }

    // Generate 6-digit verification code
    private static String generateVerificationCode() {
        return String.valueOf(100000 + new Random().nextInt(900000));
    }

    // Send verification email
    private static boolean sendVerificationEmail(String recipientEmail) {
        generatedCode = generateVerificationCode();
        final String senderEmail = "jerrywu1130@gmail.com"; 
        final String senderPassword = "pjppgvewnkzhihkg"; 
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });
        
        // sends email
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
            message.setSubject("Rhythmix - Password Reset Code");
            message.setText("Your verification code is: " + generatedCode);
            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
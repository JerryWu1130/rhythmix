import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.text.JTextComponent;

public class placeHolder {
       
    public placeHolder(JTextComponent field, String placeHolder){
        holder(field, placeHolder);
    }

    private static void holder(JTextComponent field, String placeHolder){
        field.setText(placeHolder);
        field.setForeground(Color.GRAY);
        if (field instanceof JPasswordField) 
            ((JPasswordField) field).setEchoChar((char)0);
        
        field.addFocusListener(new FocusAdapter() {
            // when user is on the field
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeHolder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    //check if its password field
                    if (field instanceof JPasswordField) 
                        ((JPasswordField) field).setEchoChar('•');
                }
            }
            // when user leaves the field
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeHolder);
                    field.setForeground(Color.GRAY);
                    //check if its password field
                    if (field instanceof JPasswordField){
                            ((JPasswordField) field).setEchoChar((char)0);
                    }
                }
                
            }
        });
    }
}
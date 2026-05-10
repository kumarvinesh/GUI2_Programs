package GUI2_Programs;
import java.awt.*;

import javax.swing.JOptionPane;

class graphicalNumberPattern {
    public static void main(String args[]) {
        String str = "";
        String s = JOptionPane.showInputDialog("Enter number");
        TextArea text = new TextArea();
        int a = Integer.parseInt(s);
        
        for (int i = 1; i <=a; i++) {
            str += i + " ";
            text.append(str+"\n");
        }
        Font font = new Font("arial", Font.BOLD, 24);
        text.setFont(font);
        JOptionPane.showMessageDialog(null, text);
    }
}

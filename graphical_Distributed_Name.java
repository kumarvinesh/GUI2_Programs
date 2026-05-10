package GUI2_Programs;
import java.awt.*;
import javax.swing.*;

class graphical_Distributed_Name {
    public static void main(String args[]) {
        String str = JOptionPane.showInputDialog("Enter your name");
        String str1 = "";
        TextArea area = new TextArea();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            str1 += ch + " ";
            area.append(str1 + "\n");
        }
        Font f = new Font("arial", Font.BOLD, 24);
        area.setFont(f);
        JOptionPane.showMessageDialog(null, area);
    }
}
package GUI2_Programs;
import java.awt.*;
import javax.swing.*;

class graphicalTable {
    public static void main(String args[]) {
        String s1 = JOptionPane.showInputDialog("Enter table number");
        String s2 = JOptionPane.showInputDialog("Enter counter number");
        String string = "";
        int table = Integer.parseInt(s1);
        int counter = Integer.parseInt(s2);
        TextArea area = new TextArea();
        Font f = new Font("arial", Font.BOLD, 24);
        for (int i = 1; i <= counter; i++) {
            string = table + " X " + i + " = " + (table * i) + "\n";
            area.append(string);
        }
        area.setFont(f);
        JOptionPane.showMessageDialog(null, area);
    }
}

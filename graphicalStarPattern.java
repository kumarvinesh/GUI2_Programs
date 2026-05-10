package GUI2_Programs;
import java.awt.*;
import javax.swing.JOptionPane;

class graphicalStarPattern {
    public static void main(String args[]) {
        String s = JOptionPane.showInputDialog("Enter number : ");
        int a = Integer.parseInt(s);
        TextArea area = new TextArea();
        String str = "";
        Font f = new Font("arial", Font.BOLD, 30);
        for (int i = 1; i <= a; i++) {
            str += "*" + " ";
            area.append(str + "\n");
        }
        area.setFont(f);
        JOptionPane.showMessageDialog(null, area);
    }
}

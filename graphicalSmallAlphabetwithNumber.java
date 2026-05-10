 package GUI2_Programs;
 import java.awt.*;
 import javax.swing.*;
 class graphicalSmallAlphabetwithNumber {
    public static void main(String args[]){
        String alphabet = JOptionPane.showInputDialog("Enter number");
        int num = Integer.parseInt(alphabet);
        TextArea area = new TextArea();
        String str = "";
        for(char ch = 97; ch<(97+num); ch++){
            str+=ch + " ";
            area.append(str + "\n");
        }
        Font f = new Font("arial",Font.BOLD,28);
        area.setFont(f);
        JOptionPane.showMessageDialog(null,area);
    }
}

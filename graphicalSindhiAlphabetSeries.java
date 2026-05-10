package GUI2_Programs;
import java.awt.*;

import javax.swing.JOptionPane;
class graphicalSindhiAlphabetSeries {
    public static void main(String args[]){
        TextArea area = new TextArea();
        int num;
        for(char ch = 64336; ch<=64633; ch++){
        num = ch;   
        area.append(num + "\t = \t" + ch + "\n");
        }
        Font f = new Font("arial",Font.BOLD,30);
        area.setFont(f);
        JOptionPane.showMessageDialog(null,area);
    }
}

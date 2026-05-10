package GUI2_Programs;
import java.awt.*;
import javax.swing.JOptionPane;
class graphicalNumberSeries {
    public static void main(String args[]){
        String str = "";
        Font font = new Font("arial",Font.BOLD,24);
        TextArea area = new TextArea();
        for(int i=1; i<=20; i++){
            str=i+" " + "\n";
            area.append(str);
        }
        area.setFont(font);
         JOptionPane.showMessageDialog(null,area);
    }
}

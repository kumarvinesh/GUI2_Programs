package GUI2_Programs;
import java.awt.*;
import javax.swing.*;
class graphicalEvenOddSeries{
public static void main(String args[]){
    TextArea area = new TextArea();
    String str = "";
    String s = JOptionPane.showInputDialog("Enter number");
    int counter = Integer.parseInt(s);
    String string = "Even\tOdd";
    for(int i=1; i<=counter; i++){
if(i%2==0){
str = i + "\t";
area.append(str);
}
else {
    str = i+ "\t";
    area.append(str);
}
// area.append(str);
    }
    area.append(string);
    JOptionPane.showMessageDialog (null,area);
    JOptionPane.showMessageDialog(null,area);
}
}
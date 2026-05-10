package GUI2_Programs;
import java.awt.*;
import javax.swing.*;
class graphicalCapitalAlphaetwithNumber {

    public static void main(String args[]){
    String str = JOptionPane.showInputDialog("Enter number");
    int num = Integer.parseInt(str);
    String str1 = "";
    TextArea a = new TextArea();
    for(char ch = 65; ch<(num+65); ch++){
      str1+=ch + " ";
      a.append(str1+"\n");
    }
    Font f = new Font("arial",Font.BOLD, 26);
    a.setFont(f);
    JOptionPane.showMessageDialog(null, a);
    } 
}

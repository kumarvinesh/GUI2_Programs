package GUI2_Programs;
import java.awt.*;
import javax.swing.*;
class graphicalCapitalAlphabetPattern {
 public static void main(String args[]){
String str1 = JOptionPane.showInputDialog("Enter Capital character");
char chr = str1.charAt(0);
String str2 = "";
TextArea area = new TextArea();
for(char ch = 65; ch<=chr; ch++){
str2+=ch + " ";
area.append(str2 +"\n");
}
Font f = new Font("arail", Font.BOLD, 24);
area.setFont(f);
JOptionPane.showMessageDialog(null,area);
 }   
}

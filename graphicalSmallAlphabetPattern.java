package GUI2_Programs;
import java.awt.*;
import javax.swing.*;
class graphicalSmallAlphabetPattern{
public static void main(String args[]){
String str1 = JOptionPane.showInputDialog("Enter small alphabet");
char ch = str1.charAt(0);
String str2 = "";
TextArea area = new TextArea();
for(char i=97; i<=ch; i++){
str2+=i + " ";
area.append(str2 + "\n");
}
Font f = new Font("arail",Font.BOLD,24);
area.setFont(f);
JOptionPane.showMessageDialog(null, area);
}
} 
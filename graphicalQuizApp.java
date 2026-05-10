package GUI2_Programs;
import java.awt.*;
import javax.swing.*;

class graphicalQuizApp {
    public static void main(String args[]) {
        TextArea area = new TextArea();
        for (int i = 1; i <= 4; i++) {
            if (i == 1) {
                String s1 = "\n\nQ.No : 1 how many primitive data types in java?\na.8\nb.9\nc.10\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 22);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'a':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 2) {
                String s1 = "\n\nQ.No:2 how many bytes does 'Float' data type take? \na.4\nb.9\nc.5\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'a':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 3) {
                String s1 = "\n\nQ.No:3 how many bytes does 'long' data type take? \na.8\nb.9\nc.10\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'a':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 4) {
                String s1 = "\n\nQ.No:4 how many bytes does 'int' data type take? \na.4\nb.2\nc.3\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'a':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 5) {
                String s1 = "\n\nQ.No:5 JDK stands for?\na.Java development kit\nb.Java deployment kit\nc.JavaScript deployment kit\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'a':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 6) {
                String s1 = "\n\nQ.No:6 What is the entry point of a program in Java?\na.main class\nb.first line of code\nc.main() method\nd.last line of code\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'c':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 7) {
                String s1 = "\n\nQ.No:7 Which class in Java is used to take input from the user?\na.Input\nb.Applier\nc.Scanner\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'c':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 8) {
                String s1 = "\n\nQ.No:8 Method used to take a string as input in Java?\na.next()\nb.nextLine()\nc.Both a. and b\nd.None of these\n\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'c':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 9) {
                String s1 = "\n\nQ.No:9 In java, recursion is\na.Method\nb.A process allowing methods to call itself\nc.The process to call methods\nd.None of these\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'b':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            } else if (i == 10) {
                String s1 = "\n\nQ.No:10 Which of the following is a valid data structure in java?\na.Array\nb.List\nc.Vector\nd.All of these\n";
                area.append(s1);
                Font f = new Font("SansSerif", Font.BOLD, 18);
                area.setFont(f);
                JOptionPane.showMessageDialog(null, area);
                String s = JOptionPane.showInputDialog("Enter suitable answer");
                char ch = s.charAt(0);
                switch (ch) {
                    case 'd':
                        String str = "correct";
                        area.append(str);
                        break;
                    default:
                        String str2 = "wrong";
                        area.append(str2);
                }
            }
        }
        JOptionPane.showMessageDialog(null, area);
    }
}

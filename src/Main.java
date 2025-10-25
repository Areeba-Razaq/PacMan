import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.border.Border;

public class Main {
    public static void main(String[] args) {

        JFrame fr = new JFrame();
        fr.setTitle("creating panels"); // to set the title
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setLayout(null);
        fr.setSize(450,450);
        fr.setVisible(true);



//        // JPanel : a GUI component that functions as a container to hold other components
//        JPanel panel1 = new JPanel();
//        panel1.setBackground(Color.red);
//        panel1.setBounds(0,0,200,200);
//
//        JPanel panel2 = new JPanel();
//        panel2.setBackground(Color.blue);
//        panel2.setBounds(200,0,200,200);
//
//        JPanel panel3 = new JPanel();
//        panel3.setBackground(Color.green);
//        panel3.setBounds(0,200,400,200);

//        JFrame fr = new JFrame();
//        fr.setTitle("creating panels"); // to set the title
//        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        fr.setLayout(null);
//        fr.setSize(450,450);
//        fr.setVisible(true);
//        fr.add(panel1);
//        fr.add(panel2);
//        fr.add(panel3);

// we can also add imageicons to the label
//        ImageIcon image = new ImageIcon("nn.jpg");
//        Border border = BorderFactory.createLineBorder(Color.BLACK,3);
//
//        JLabel label = new JLabel();
//        label.setText("Hey, How are you pretty girl?");
//        label.setIcon(image);
//        label.setHorizontalTextPosition(JLabel.CENTER); // this can set the text to right,senter or left of the image
//        label.setVerticalTextPosition(JLabel.TOP); // this can set to the top,bottom,center
//        label.setFont(new Font("MV boli",Font.ITALIC,50)); // to change font of your choice
//        label.setForeground(new Color(100,120,100)); // to set the color of text
//        label.setBackground(new Color(50,60,60)); // to set the background color
//        label.setOpaque(true); // to show the background color
//        label.setBorder(border); // to set the border
//// to set the label at any point in the frame
////        label.setVerticalAlignment(JLabel.TOP);
////        label.setHorizontalAlignment(JLabel.LEFT);
//
//// if you want to set the label at position of your own desire
////        label.setBounds(0,0,300,100); // refer to line 51 , this will fix the position of label
//
//        JFrame fr = new JFrame();
//
//        fr.setTitle("My first frame"); // to set the title
//        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // to close the application otherwise
//        // the window will cause but the programme will remain executing
//
//        fr.setSize(400,400); // to set the size
//
//        ImageIcon img = new ImageIcon("logo.jpg");
//        fr.setIconImage(img.getImage());
////         images should be placed outside src folder!!
//
////        fr.getContentPane().setBackground(Color.BLACK);
////        fr.getContentPane().setBackground(new Color(120,130,140));
////         you can put value of rgb to form color of your choice
//// if you want to pick colors by hex vallues:
//        fr.getContentPane().setBackground(new Color(0x123456));
//
//        fr.setLayout(new FlowLayout());
//        fr.add(label);
//        fr.pack();
//
//        fr.setLayout(null);
//        fr.setVisible(true); // to view the frame
    }

}
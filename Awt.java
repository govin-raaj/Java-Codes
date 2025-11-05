import java.awt.*;
public class Awt extends Frame{
    Awt(){
        Button b= new Button();
        b.setBounds(30,100,80,30);
        setSize(400,400);
        setLayout(null);
        setVisible(true);
        add(b);
    }
    public static void main(String args[]) {
        //Awt a1= new Awt();
    }
}

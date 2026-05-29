import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ClickMover extends JFrame implements MouseListener
{
    JLabel label;

    public ClickMover()
    {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(815,840);
        this.setTitle("Demo");
        this.setLocationRelativeTo(null);
        this.setLayout(null);
                            
        JLabel label =new JLabel();
        label.setBounds(0,0,815,840);
        label.setBackground(Color.cyan);
        label.setOpaque(true);
        label.addMouseListener(this);
        this.add(label);
        this.setVisible(true);
    }

    public static void main(String[] args)
    {
        ClickMover c = new ClickMover();
    }

    @Override
    public void mouseClicked(MouseEvent arg0)
    {   
        System.out.println(arg0.getX());
    }

    @Override
    public void mouseEntered (MouseEvent arg0)
    {   
        
    }

    @Override
    public void mouseExited(MouseEvent arg0)
    {   
        
    }

    @Override
    public void mousePressed(MouseEvent arg0)
    {   
        
    }

    @Override
    public void mouseReleased(MouseEvent arg0)
    {   
        
    }
}
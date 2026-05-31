import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class ShowImageJFrame extends JFrame implements MouseListener
{

    private int[][] moves;
    private boolean once;
    private boolean twice;
    private int side;
    private String whichColor;

    public ShowImageJFrame(String imagePath, Board board, int spot)
    {
        side = spot;
        once = false;
        once = false;
        if (spot == 100)
        {
            whichColor = "White";
        }
        else if (spot == 1000)
        {
            whichColor = "Black";
        }
        moves=new int[2][2];
        moves[1][1]=1;
        JPanel panel= new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                /*ImageIcon imageIcon =new ImageIcon(imagePath);
                Image image = imageIcon.getImage();
                if (image  != null)
                {
                    int x  = (getWidth()-image.getWidth(null)) / 2;
                    int y  = (getHeight()-image.getHeight(null)) / 2;
                    g.drawImage(image, x, y, this);
                }*/
                
                paintBoard(g);

                //if (whichColor.equals("White"))
                //{
                    for (int r=0;r<8;r++)
                    {
                        for (int c=0;c<8;c++) {
                            if (board.getPiece(r,c) instanceof Pawn) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_pawn.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_pawn.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof King) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_king.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_king.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Queen) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_queen.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_queen.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Knight) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_horse.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_horse.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Bishop) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_bishop.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_bishop.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Rook) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_rook.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_rook.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Ninja) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_ninja.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_ninja.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Checker) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_checker.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_checker.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Bird) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_bird.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_bird.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Hunter) {
                                if (board.getPiece(r,c).getColor().equals("Black"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_hunter.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_hunter.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Wall) {
                                ImageIcon imageIcon =new ImageIcon("assets/wall.png");
                                Image image = imageIcon.getImage();
                                
                                if (image  != null)
                                {
                                    g.drawImage(image, c*100, r*100, 100, 100,this);
                                }
                            }
                        }
                    }
                //}
                /*else if (whichColor.equals("Black"))
                {
                    for (int r=0;r<8;r++)
                    {
                        for (int c=0;c<8;c++) {
                            if (board.getPiece(r,c) instanceof Pawn) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_pawn.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_pawn.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof King) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_queen.png");//This is really wierd but its what i thought of doing...
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_queen.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Queen) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_king.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_king.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Knight) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_horse.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_horse.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Bishop) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_bishop.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_bishop.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                            if (board.getPiece(r,c) instanceof Rook) {
                                if (board.getPiece(r,c).getColor().equals("White"))
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/black_rook.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                                else
                                {
                                    ImageIcon imageIcon =new ImageIcon("assets/white_rook.png");
                                    Image image = imageIcon.getImage();
                                    
                                    if (image  != null)
                                    {
                                        g.drawImage(image, c*100, r*100, 100, 100,this);
                                    }
                                }
                            }
                        }
                    }
                }*/
                
                /*ImageIcon imageIcon =new ImageIcon("assets/black_pawn.png");
                Image image = imageIcon.getImage();
                
                if (image  != null)
                {
                    g.drawImage(image, 100, 100, 100, 100,this);
                }*/
            }
        };

        
        panel.addMouseListener(this);

        this.getContentPane().add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(815,840);
        setLocation(side,100);
        setVisible(true);
    }

    public int[] getMoves()
    {
        int[] moveReturn = new int[4];
        moveReturn[0] = moves[0][0];
        moveReturn[1] = moves[0][1];
        moveReturn[2] = moves[1][0];
        moveReturn[3] = moves[1][1];
        return moveReturn;
    }

    public void resetMoves()
    {
        moves[0][0] = 0;
        moves[0][1] = 0;
        moves[1][0] = 0;
        moves[1][1] = 1;

        twice = false;
    }

    public boolean getTwice()
    {
        return twice;
    }

    public void paintBoard(Graphics pane)
    {
        pane.setColor(Color.white);
        //pane.fillRect(20, 200, 10000, 60);
        for (int i = 0;i<8;i++) {
            if (i % 2 == 0) {
                for (int k = 0;k<9;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);
                }
            }
            else{
                for (int k = 1;k<8;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);                    
                }
            }
        }
        pane.setColor(Color.LIGHT_GRAY);
        //pane.fillRect(20, 200, 10000, 60);
        for (int i = 0;i<8;i++) {
            if (i % 2 == 0) {
                for (int k = 1;k<9;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);
                }
            }
            else{
                for (int k = 0;k<8;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);                    
                }
            }
        }
        /*pane.setColor(Color.green);
        //pane.fillRect(20, 200, 10000, 60);
        for (int i = 0;i<8;i++) {
            if (i % 2 == 1) {
                for (int k = 1;k<9;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);                    
                }
            }
            else{
                for (int k = 0;k<8;k=k+2) {
                    pane.fillRect(100 * k, 100 * i, 100, 100);                    
                }
            }
        }*/
    }

    @Override
    public void mouseClicked(MouseEvent arg0)
    {   
        System.out.println("click");
        if (once)
        {
            moves[1][1] = (7-((800-arg0.getX()) / 100));
            moves[1][0] = (7-((800-arg0.getY()) / 100));
            // System.out.println(moves[1][0]);
            once = false;
            twice = true;
            // System.out.println("twice true" + twice);
        }
        else
        {
            moves[0][1] = (7-((800-arg0.getX()) / 100));
            moves[0][0] = (7-((800-arg0.getY()) / 100));
            // System.out.println(moves[1][0]);
            once = true;
            twice = false;
        }
        /*if (once) { //This was an unfortunate attempt at rotating the board.
            if (whichColor.equals("White"))//this makes an attempt to flip where the person clicks 
            {
                moves[1][1] = (7-((800-arg0.getX()) / 100));
                moves[1][0] = (7-((800-arg0.getY()) / 100));
                // System.out.println(moves[1][0]);
                once = false;
                twice = true;
                // System.out.println("twice true" + twice);
            }
            else if (whichColor.equals("Black"))
            {
                moves[1][1] = (((800-arg0.getX()) / 100));
                moves[1][0] = (((800-arg0.getY()) / 100));
                // System.out.println(moves[1][0]);
                once = false;
                twice = true;
            }
        }
        else {
            if (whichColor.equals("White"))
            {
                moves[0][1] = (7-((800-arg0.getX()) / 100));
                moves[0][0] = (7-((800-arg0.getY()) / 100));
                // System.out.println(moves[1][0]);
                once = true;
                twice = false;
                // System.out.println("twice true" + twice);
            }
            else if (whichColor.equals("Black"))
            {
                moves[0][1] = (((800-arg0.getX()) / 100));
                moves[0][0] = (((800-arg0.getY()) / 100));
                // System.out.println(moves[1][0]);
                once = true;
                twice = false;
            }
        }*/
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
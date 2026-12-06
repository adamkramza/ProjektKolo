import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;


class RamkaRysunku extends JFrame
{
    public static final int SZEROKOSC = 600;
    public static final int WYSOKOSC = 600;

    public RamkaRysunku()
    {
        setTitle("ProjektKoło");
        setSize(SZEROKOSC,WYSOKOSC);

        setResizable(false);

        PanelRysunku panel = new PanelRysunku();
        Container powZawartosci = getContentPane();
        powZawartosci.add(panel);
        panel.setBackground(Color.WHITE);

    }

}

class PanelRysunku extends JPanel
{
        @Override
        public void paintComponent(Graphics g)
{
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        double lewyX=100;
        double gornyY=100;
        double szerokosc = 400;
        double wysokosc = 400;

    Ellipse2D kolo = new Ellipse2D.Double(lewyX, gornyY,szerokosc,wysokosc);
    g2.setColor(Color.CYAN);
    g2.fill(kolo);

    g2.setColor(Color.BLACK);
    g2.draw(kolo);

    Line2D osX = new Line2D.Double(50,300,550,300);
    Line2D osY = new Line2D.Double(300,50,300,550);

    g2.setColor(Color.BLACK);
    g2.draw(osX);
    g2.draw(osY);

}




}





public class Main
{
    public static void main(String[] args)
    {
        RamkaRysunku ramka = new RamkaRysunku();
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.setVisible(true);
    }


}
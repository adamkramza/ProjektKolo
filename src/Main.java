import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.util.ArrayList;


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
    private double r;
    private ArrayList<Punkt> lista;

    public PanelRysunku()
    {
        oblicz(5);
    }

    public void oblicz(double r)
    {
        this.r = r;

        Algorytm at = new Algorytm();
        lista = at.obliczPunkty(r);

        repaint();
    }

    @Override
    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;


        int srodekX = getWidth() / 2;
        int srodekY = getHeight() / 2;


        double skala = 200.0 / Math.max(1.0, r);
        double promien = r * skala;


        Ellipse2D kolo = new Ellipse2D.Double(
                srodekX - promien,
                srodekY - promien,
                2 * promien,
                2 * promien);

        g2.setColor(new Color(220, 235, 255));
        g2.fill(kolo);


        g2.setColor(Color.LIGHT_GRAY);

        for (int i = -(int) r; i <= (int) r; i++)
        {
            double x = srodekX + i * skala;
            double y = srodekY - i * skala;

            g2.draw(new Line2D.Double(
                    x, srodekY - promien,
                    x, srodekY + promien));

            g2.draw(new Line2D.Double(
                    srodekX - promien, y,
                    srodekX + promien, y));
        }


        g2.setColor(Color.BLACK);
        g2.draw(kolo);


        Line2D osX = new Line2D.Double(
                srodekX - 230, srodekY,
                srodekX + 230, srodekY);

        Line2D osY = new Line2D.Double(
                srodekX, srodekY - 230,
                srodekX, srodekY + 230);

        g2.draw(osX);
        g2.draw(osY);

        g2.drawString("X", srodekX + 235, srodekY);
        g2.drawString("Y", srodekX + 5, srodekY - 235);
        g2.drawString("0", srodekX + 5, srodekY + 15);


        g2.setColor(Color.BLUE);

        for (Punkt p : lista)
        {
            double x = srodekX + p.x * skala;
            double y = srodekY - p.y * skala;

            Ellipse2D punkt = new Ellipse2D.Double(
                    x - 4, y - 4, 8, 8);

            g2.fill(punkt);
        }


        g2.setColor(Color.BLACK);

        g2.drawString("Promien: " + r, 20, 25);
        g2.drawString("Liczba punktow: " + lista.size(), 20, 45);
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
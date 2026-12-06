import java.util.ArrayList;

public class Algorytm {

    public ArrayList<Punkt> obliczPunkty(double r)
    {
        ArrayList<Punkt> lista = new ArrayList<Punkt>();
        for(int x = -(int) r; x<= (int) r; x++)
        {
            for (int y = -(int)r; y<=(int)r; y++)
            {
                if(x*x+y*y<=r*r)
                {
                    lista.add(new Punkt(x,y));
                }
            }
        }
        return lista;

    }

}

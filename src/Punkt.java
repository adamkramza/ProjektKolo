public class Punkt {

    protected int x;
    protected int y;


    public Punkt(int x, int y)
    {
        this.x=x;
        this.y=y;

    }

    @Override
    public String toString()
    {
        return "("+x+", "+y+")";
    }
}

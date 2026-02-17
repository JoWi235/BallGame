import GLOOP.*;

public class Spielfeld
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private GLQuader untergrund;
    private double breite;
    private double tiefe;
    
    public Spielfeld(double pBreite, double pTiefe)
    {
        untergrund = new GLQuader(0,0,0,pBreite, 5, pTiefe);
        breite = pBreite;
        tiefe = pTiefe;
    }

    public double gibBreite(){
        return breite;
    }

    public double gibTiefe(){
        return tiefe;
    }
}



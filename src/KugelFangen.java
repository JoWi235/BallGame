import GLOOP.*;

import java.util.ArrayList;

public class KugelFangen {

    private GLKamera cam;
    private GLLicht light;
    private GLTastatur tasten;
    private GLHimmel himmel;

    private Spielfeld spielfeld;
    private Box box;

    long letzteZeit = System.currentTimeMillis();
    double zeitPuffer;

    private int anzahlKugeln;

    ArrayList<Kugel> kugeln;

    public KugelFangen() {

        spielfeld = new Spielfeld(1000, 1000);
        box = new Box(100, 100, spielfeld);

        cam = new GLKamera();
        cam.setzePosition(0, 500, 1000);
        light = new GLLicht();
        tasten = new GLTastatur();
        himmel = new GLHimmel("src/Texturen/sterne.jpg");

        kugeln = new ArrayList();

        anzahlKugeln = 100;

        fuehreAus();
    }

    public void fuehreAus(){
        erstelleKugeln(anzahlKugeln);
        while(!tasten.esc()) {

            long jetzt = System.currentTimeMillis();
            double deltaZeit = (jetzt - letzteZeit) / 1000.0;
            zeitPuffer += deltaZeit;
            letzteZeit = jetzt;

            while(zeitPuffer >= 0.01){

                for (Kugel k : kugeln) {
                    k.update();
                }

                box.update();

                if(won()){
                    System.out.println("You Won!!!");
                    Sys.beenden();
                }

                zeitPuffer -= 0.01;
            }
        }
    }

    private boolean won(){
        int inActive = 0;
        for (Kugel k : kugeln){
            if (k.getStatus() == Kugel.Status.INACTIVE){
                inActive++;
            }
        }
        return (anzahlKugeln == inActive);
    }

    private void erstelleKugeln(int anzahl){
        for (int i = 0; i < anzahl; i++) {
            kugeln.add(new Kugel(box, spielfeld));
        }
    }
}

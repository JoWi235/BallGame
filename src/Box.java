import GLOOP.*;

public class Box {

    private GLQuader box;
    private double breite, tiefe;

    private GLVektor position;

    private boolean left, right, forward, backward;
    private double spielfeldMaxX, spielfeldMinX, spielfeldMaxZ, spielfeldMinZ;


    private GLTastatur keyboard;

    public Box(double pBreite, double pTiefe, Spielfeld spielfeld) {

        keyboard = new GLTastatur();



        spielfeldMinX = -(spielfeld.gibBreite()/2);
        spielfeldMaxX = spielfeld.gibBreite()/2;
        spielfeldMinZ = -(spielfeld.gibTiefe()/2);
        spielfeldMaxZ = spielfeld.gibTiefe()/2;

        breite = pBreite;
        tiefe = pTiefe;

        position = new GLVektor(0, 12.5, 0);

        box = new GLQuader(position, breite, 10, tiefe);
        box.setzeMaterial(GLMaterial.ROTGLAS);
    }

    public void update(){
        getActiveKeys();
        bewege();
    }

    private void getActiveKeys(){
        //optimiert von intelliJ
        left = keyboard.istGedrueckt('a');
        right = keyboard.istGedrueckt('d');
        forward = keyboard.istGedrueckt('s');
        backward = keyboard.istGedrueckt('w');
    }

    private void changePos(){
        if(left && spielfeldMinX < position.x) position.x--;
        if(right && spielfeldMaxX > position.x) position.x++;
        if(backward && spielfeldMinZ < position.z) position.z--;
        if(forward && spielfeldMaxZ > position.z) position.z++;
    }

    private void bewege(){
        changePos();
        box.setzePosition(position);
    }

    public double gibBreite() {
        return breite;
    }

    public double gibTiefe() {
        return tiefe;
    }

    public double gibX(){
        return position.x;
    }

    public double gibZ(){
        return position.z;
    }

    public GLVektor getPosition() {
        return position;
    }
}

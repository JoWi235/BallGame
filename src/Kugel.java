import GLOOP.*;
import java.util.Random;

public class Kugel {

    enum Status{
        ACTIVE,
        INACTIVE
    }

    private double radius;
    private GLVektor position;

    private Status status;

    private GLVektor velocity;
    private GLKugel kugel;

    private double spielfeldMaxX, spielfeldMinX, spielfeldMaxZ, spielfeldMinZ;

    private Box box;


    public Kugel(Box box, Spielfeld spielfeld) {
        radius = 6;

        this.box = box;

        status = Status.ACTIVE;

        spielfeldMinX = -(spielfeld.gibBreite()/2);
        spielfeldMaxX = spielfeld.gibBreite()/2;
        spielfeldMinZ = -(spielfeld.gibTiefe()/2);
        spielfeldMaxZ = spielfeld.gibTiefe()/2;

        position = new GLVektor(
                randomDouble(spielfeldMinX, spielfeldMaxX),
                5.5,
                randomDouble(spielfeldMinZ, spielfeldMaxZ)
        );

        velocity = new GLVektor(
                randomDouble(-2,2),
                0,
                randomDouble(-2,2)
        );

        kugel = new GLKugel(position, radius);
        kugel.setzeMaterial(GLMaterial.GOLD);
    }

    public void update(){
        if (status == Status.ACTIVE){

            changeDirectionByEndOfField();

            if(checkIfInBox()){
                status = Status.INACTIVE;
            }

            bewege();
        }else {
            loescheDich();
        }

    }

    private void bewege(){

        position = Util.vektorAdd(position, velocity);
        kugel.setzePosition(position);
    }

    private void changeDirectionByEndOfField(){
        if (position.x >= spielfeldMaxX || position.x <= spielfeldMinX){
            velocity.x = -(velocity.x);
        }
        if (position.z >= spielfeldMaxZ || position.z <= spielfeldMinZ){
            velocity.z = -(velocity.z);
        }
    }

    private boolean checkIfInBox(){
        return (kugel.gibX() - radius < box.gibX() + box.gibBreite() / 2 &&
            kugel.gibX() + radius > box.gibX() - box.gibBreite() / 2 &&
            kugel.gibZ() - radius < box.gibZ() + box.gibTiefe() / 2 &&
            kugel.gibZ() + radius > box.gibZ() - box.gibTiefe() / 2);
    }

    private void loescheDich(){
        kugel.setzeSichtbarkeit(false);
    }

    public Status getStatus() {
        return status;
    }

    private double randomDouble(double rangeMin, double rangeMax){
        Random r = new Random();
        double randomValue = rangeMin + (rangeMax - rangeMin) * r.nextDouble();
        return randomValue;
    }
}

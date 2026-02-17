import GLOOP.*;

public class Util {
    public static GLVektor vektorAdd(GLVektor base, GLVektor tooAdd){
        GLVektor result = new GLVektor(0, 0, 0);

        result.x = base.x + tooAdd.x;
        result.y = base.y + tooAdd.y;
        result.z = base.z + tooAdd.z;

        return result;
    }


}
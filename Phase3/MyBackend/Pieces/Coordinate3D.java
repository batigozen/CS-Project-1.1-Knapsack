package Phase3.MyBackend.Pieces;

public class Coordinate3D {
    public int x;
    public int y;
    public int z;

    public Coordinate3D() {
    }

    public Coordinate3D(Coordinate3D c){
        x = c.x;
        y = c.y;
        z = c.z;
    }
    public Coordinate3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }
    
}

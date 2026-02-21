package nro.models.player;

public class PetFollow {

    private int id;
    private int iconID;
    private int width;
    private int height;
    private byte nFrame;

    public PetFollow() {}

    public PetFollow(int id, int iconID, int width, int height, byte nFrame) {
        this.id = id;
        this.iconID = iconID;
        this.width = width;
        this.height = height;
        this.nFrame = nFrame;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIconID() {
        return iconID;
    }

    public void setIconID(int iconID) {
        this.iconID = iconID;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public byte getnFrame() {
        return nFrame;
    }

    public void setnFrame(byte nFrame) {
        this.nFrame = nFrame;
    }

    public byte getNFrame() {
        return nFrame;
    }
}

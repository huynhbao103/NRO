
package nro.models;

/**
 *
 * @author bkt
 */
public class Part {

    private short id;

    private byte type;

    private int[][] partData;

    public short getId() {
        return id;
    }

    public void setId(short id) {
        this.id = id;
    }

    public byte getType() {
        return type;
    }

    public void setType(byte type) {
        this.type = type;
    }

    public int[][] getPartData() {
        return partData;
    }

    public void setPartData(int[][] partData) {
        this.partData = partData;
    }

    public int getIcon(int index) {
        if (partData != null && index >= 0 && index < partData.length) {
            return partData[index][0]; 
        } else {
            return -1; 
        }
    }
}

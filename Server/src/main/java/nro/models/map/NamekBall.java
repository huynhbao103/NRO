package nro.models.map;

import nro.services.ItemMapService;
import nro.services.Service;

/**
 * @author outcast c-cute hột me 😳
 */

public class NamekBall extends ItemMap {

    private boolean isHolding;
    private boolean isCleaning;
    private boolean isStone;
    private long cleaningTime;
    private int index;
    private String holderName;

    public boolean isHolding() {
        return this.isHolding;
    }

    public void setHolding(boolean holding) {
        isHolding = holding;
    }

    public boolean isCleaning() {
        return isCleaning;
    }

    public void setCleaning(boolean cleaning) {
        isCleaning = cleaning;
    }

    public boolean isStone() {
        return isStone;
    }

    public void setStone(boolean stone) {
        isStone = stone;
    }

    public long getCleaningTime() {
        return cleaningTime;
    }

    public void setCleaningTime(long cleaningTime) {
        this.cleaningTime = cleaningTime;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName != null ? holderName : "";
    }

    public NamekBall(Zone zone, int tempId, int quantity, int x, int y, long playerId) {
        super(zone, tempId, quantity, x, y, playerId);
        setHolderName("");
    }

    @Override
    public void update() {
        if (isCleaning && cleaningTime > 0) {
            cleaningTime--;
        }
    }

    public void setZone(Zone newZone) {
        this.zone.removeItemMap(this);
        this.zone = newZone;
        this.zone.addItem(this);
    }

    @Override
    public void reAppearItem() {
        if (isHolding) {
            ItemMapService.gI().sendItemMapDisappear(this);
        } else {
            Service.getInstance().dropItemMap(this.zone, this);
        }
    }

}

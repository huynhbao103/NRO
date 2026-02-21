package nro.models.kigui;

import nro.models.item.Item;

/**
 * @author outcast c-cute hột me 😳
 */
public class KiGuiItem extends Item {
    private int consignID;
    private long consignorID;
    private int priceGold;
    private int priceGem;
    private byte tab;
    private int sold;
    private boolean upTop;
    private long timeConsign;
    private String consignName = "";
    private boolean isSuKien;

    public int getConsignID() {
        return consignID;
    }

    public void setConsignID(int consignID) {
        this.consignID = consignID;
    }

    public long getConsignorID() {
        return consignorID;
    }

    public void setConsignorID(long consignorID) {
        this.consignorID = consignorID;
    }

    public int getPriceGold() {
        return priceGold;
    }

    public void setPriceGold(int priceGold) {
        this.priceGold = priceGold;
    }

    public int getPriceGem() {
        return priceGem;
    }

    public void setPriceGem(int priceGem) {
        this.priceGem = priceGem;
    }

    public byte getTab() {
        return tab;
    }

    public void setTab(byte tab) {
        this.tab = tab;
    }

    public int getSold() {
        return sold;
    }

    public void setSold(int sold) {
        this.sold = sold;
    }

    public boolean isUpTop() {
        return upTop;
    }

    public void setUpTop(boolean upTop) {
        this.upTop = upTop;
    }

    public long getTimeConsign() {
        return timeConsign;
    }

    public void setTimeConsign(long timeConsign) {
        this.timeConsign = timeConsign;
    }

    public String getConsignName() {
        return consignName;
    }

    public void setConsignName(String consignName) {
        this.consignName = consignName;
    }

    public boolean isSuKien() {
        return isSuKien;
    }

    public void setSuKien(boolean suKien) {
        isSuKien = suKien;
    }
}

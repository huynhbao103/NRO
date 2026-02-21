/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.card;

import nro.models.item.ItemOption;
import java.util.ArrayList;

/**
 *
 * @author 💖 baoooooo 💖
 */
public class CardTemplate {

    private int id;
    private int itemID;
    private byte rank;
    private byte maxAmount;
    private byte type;
    private int icon;
    private String name;
    private String info;
    private short mobID;
    private short head;
    private short body;
    private short leg;
    private short bag;
    private short aura;
    private ArrayList<ItemOption> options;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getItemID() {
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    public byte getRank() {
        return rank;
    }

    public void setRank(byte rank) {
        this.rank = rank;
    }

    public byte getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(byte maxAmount) {
        this.maxAmount = maxAmount;
    }

    public byte getType() {
        return type;
    }

    public void setType(byte type) {
        this.type = type;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public short getMobID() {
        return mobID;
    }

    public void setMobID(short mobID) {
        this.mobID = mobID;
    }

    public short getHead() {
        return head;
    }

    public void setHead(short head) {
        this.head = head;
    }

    public short getBody() {
        return body;
    }

    public void setBody(short body) {
        this.body = body;
    }

    public short getLeg() {
        return leg;
    }

    public void setLeg(short leg) {
        this.leg = leg;
    }

    public short getBag() {
        return bag;
    }

    public void setBag(short bag) {
        this.bag = bag;
    }

    public short getAura() {
        return aura;
    }

    public void setAura(short aura) {
        this.aura = aura;
    }

    public ArrayList<ItemOption> getOptions() {
        return options;
    }

    public void setOptions(ArrayList<ItemOption> options) {
        this.options = options;
    }

    public static CardTemplateBuilder builder() {
        return new CardTemplateBuilder();
    }

    public static class CardTemplateBuilder {
        private int id;
        private int itemID;
        private byte rank;
        private byte maxAmount;
        private byte type;
        private int icon;
        private String name;
        private String info;
        private short mobID;
        private short head;
        private short body;
        private short leg;
        private short bag;
        private short aura;
        private ArrayList<ItemOption> options;

        CardTemplateBuilder() {}

        public CardTemplateBuilder id(int id) { this.id = id; return this; }
        public CardTemplateBuilder itemID(int itemID) { this.itemID = itemID; return this; }
        public CardTemplateBuilder rank(byte rank) { this.rank = rank; return this; }
        public CardTemplateBuilder maxAmount(byte maxAmount) { this.maxAmount = maxAmount; return this; }
        public CardTemplateBuilder type(byte type) { this.type = type; return this; }
        public CardTemplateBuilder icon(int icon) { this.icon = icon; return this; }
        public CardTemplateBuilder name(String name) { this.name = name; return this; }
        public CardTemplateBuilder info(String info) { this.info = info; return this; }
        public CardTemplateBuilder mobID(short mobID) { this.mobID = mobID; return this; }
        public CardTemplateBuilder head(short head) { this.head = head; return this; }
        public CardTemplateBuilder body(short body) { this.body = body; return this; }
        public CardTemplateBuilder leg(short leg) { this.leg = leg; return this; }
        public CardTemplateBuilder bag(short bag) { this.bag = bag; return this; }
        public CardTemplateBuilder aura(short aura) { this.aura = aura; return this; }
        public CardTemplateBuilder options(ArrayList<ItemOption> options) { this.options = options; return this; }

        public CardTemplate build() {
            CardTemplate template = new CardTemplate();
            template.setId(id);
            template.setItemID(itemID);
            template.setRank(rank);
            template.setMaxAmount(maxAmount);
            template.setType(type);
            template.setIcon(icon);
            template.setName(name);
            template.setInfo(info);
            template.setMobID(mobID);
            template.setHead(head);
            template.setBody(body);
            template.setLeg(leg);
            template.setBag(bag);
            template.setAura(aura);
            template.setOptions(options);
            return template;
        }
    }
}

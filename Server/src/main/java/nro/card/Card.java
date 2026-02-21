/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.card;

import com.google.gson.annotations.SerializedName;

/**
 *
 * @author 💖 baoooooo 💖
 */
public class Card {

    @SerializedName("id")
    private int id;
    @SerializedName("amount")
    private int amount;
    @SerializedName("level")
    private int level;
    @SerializedName("use")
    private boolean isUse;
    private transient CardTemplate cardTemplate;

    public void addAmount(int amount) {
        this.amount += amount;
        if (this.amount >= cardTemplate.getMaxAmount()) {
            levelUp();
        }
    }

    private void levelUp() {
        this.amount = 0;
        this.level++;
    }

    public void setTemplate() {
        cardTemplate = CardManager.getInstance().find(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean isUse() {
        return isUse;
    }

    public void setUse(boolean use) {
        isUse = use;
    }

    public CardTemplate getCardTemplate() {
        return cardTemplate;
    }

    public void setCardTemplate(CardTemplate cardTemplate) {
        this.cardTemplate = cardTemplate;
    }
}

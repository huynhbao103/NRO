/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.attr;

import nro.utils.TimeUtil;

/**
 *
 * @author 💖 baoooooo 💖
 */
public class Attribute {

    private int id;
    private int value;
    private int time;
    private AttributeTemplate template;
    private transient boolean changed;

    public Attribute(int id, int templateID, int value, int time) {
        this.id = id;
        this.value = value;
        this.time = time;
        this.template = AttributeTemplateManager.getInstance().find(templateID);
    }

    public Attribute() {}

    public static AttributeBuilder builder() {
        return new AttributeBuilder();
    }

    public static class AttributeBuilder {
        private int id;
        private int templateID;
        private int value;
        private int time;

        AttributeBuilder() {}

        public AttributeBuilder id(int id) {
            this.id = id;
            return this;
        }

        public AttributeBuilder templateID(int templateID) {
            this.templateID = templateID;
            return this;
        }

        public AttributeBuilder value(int value) {
            this.value = value;
            return this;
        }

        public AttributeBuilder time(int time) {
            this.time = time;
            return this;
        }

        public Attribute build() {
            return new Attribute(id, templateID, value, time);
        }
    }

    public boolean update() {
        if (time > 0) {
            time--;
            setChanged();
            return true;
        }
        return false;
    }

    public void setChanged() {
        changed = true;
    }

    public boolean isExpired() {
        return time == 0;
    }

    @Override
    public String toString() {
        String text = template.getName().replaceAll("#value", String.valueOf(this.value));
        if (time != -1) {
            String strTimeAgo = TimeUtil.getTimeAgo(time);
            text += " trong vòng " + strTimeAgo;
        }
        return text;

    }

    public void setValue(int value) {
        this.value = value;
        setChanged();
    }

    public void setTime(int time) {
        this.time = time;
        setChanged();
    }

    public void setTemplate(AttributeTemplate template) {
        this.template = template;
        setChanged();
    }

    public int getId() {
        return id;
    }

    public int getValue() {
        return value;
    }

    public int getTime() {
        return time;
    }

    public AttributeTemplate getTemplate() {
        return template;
    }

    public boolean isChanged() {
        return changed;
    }

}

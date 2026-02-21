/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.attr;

/**
 *
 * @author 💖 baoooooo 💖
 */
public class AttributeTemplate {

    private int id;
    private String name;

    public AttributeTemplate(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public AttributeTemplate() {}

    public static AttributeTemplateBuilder builder() {
        return new AttributeTemplateBuilder();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static class AttributeTemplateBuilder {
        private int id;
        private String name;

        AttributeTemplateBuilder() {}

        public AttributeTemplateBuilder id(int id) {
            this.id = id;
            return this;
        }

        public AttributeTemplateBuilder name(String name) {
            this.name = name;
            return this;
        }

        public AttributeTemplate build() {
            return new AttributeTemplate(id, name);
        }
    }
}

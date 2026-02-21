/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nro.power;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author Kitak
 */
@Getter
@Setter
@AllArgsConstructor
@Builder
public class Caption {

    private int id;
    private String earth, saiya, namek;
    private long power;

    public Caption() {}

    public Caption(int id, String earth, String saiya, String namek, long power) {
        this.id = id;
        this.earth = earth;
        this.saiya = saiya;
        this.namek = namek;
        this.power = power;
    }

    public static CaptionBuilder builder() {
        return new CaptionBuilder();
    }

    public static class CaptionBuilder {
        private int id;
        private String earth, saiya, namek;
        private long power;

        public CaptionBuilder id(int id) { this.id = id; return this; }
        public CaptionBuilder earth(String earth) { this.earth = earth; return this; }
        public CaptionBuilder saiya(String saiya) { this.saiya = saiya; return this; }
        public CaptionBuilder namek(String namek) { this.namek = namek; return this; }
        public CaptionBuilder power(long power) { this.power = power; return this; }

        public Caption build() {
            return new Caption(id, earth, saiya, namek, power);
        }
    }

    public int getId() {
        return id;
    }

    public long getPower() {
        return power;
    }

    public String getCaption(int planet) {
        String caption = earth;
        if (planet == 1) {
            caption = namek;
        } else if (planet == 2) {
            caption = saiya;
        }
        return caption;
    }
}

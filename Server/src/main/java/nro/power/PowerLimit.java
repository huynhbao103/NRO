/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nro.power;

/**
 *
 * @author Kitak
 */
public class PowerLimit {

    private int id;
    private long power;
    private int hp;
    private int mp;
    private int damage;
    private int defense;
    private int critical;

    public PowerLimit(int id, long power, int hp, int mp, int damage, int defense, int critical) {
        this.id = id;
        this.power = power;
        this.hp = hp;
        this.mp = mp;
        this.damage = damage;
        this.defense = defense;
        this.critical = critical;
    }

    public PowerLimit() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getPower() {
        return power;
    }

    public void setPower(long power) {
        this.power = power;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMp() {
        return mp;
    }

    public void setMp(int mp) {
        this.mp = mp;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getCritical() {
        return critical;
    }

    public void setCritical(int critical) {
        this.critical = critical;
    }

    public static PowerLimitBuilder builder() {
        return new PowerLimitBuilder();
    }

    public static class PowerLimitBuilder {
        private int id;
        private long power;
        private int hp;
        private int mp;
        private int damage;
        private int defense;
        private int critical;

        public PowerLimitBuilder id(int id) {
            this.id = id;
            return this;
        }

        public PowerLimitBuilder power(long power) {
            this.power = power;
            return this;
        }

        public PowerLimitBuilder hp(int hp) {
            this.hp = hp;
            return this;
        }

        public PowerLimitBuilder mp(int mp) {
            this.mp = mp;
            return this;
        }

        public PowerLimitBuilder damage(int damage) {
            this.damage = damage;
            return this;
        }

        public PowerLimitBuilder defense(int defense) {
            this.defense = defense;
            return this;
        }

        public PowerLimitBuilder critical(int critical) {
            this.critical = critical;
            return this;
        }

        public PowerLimit build() {
            return new PowerLimit(id, power, hp, mp, damage, defense, critical);
        }
    }
}

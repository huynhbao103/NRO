/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.models.map.dungeon;

import nro.consts.Cmd;
import nro.models.map.dungeon.zones.ZDungeon;
import nro.models.player.Player;
import nro.server.io.Message;
import nro.services.Service;
import nro.utils.Log;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author 💖 baoooooo 💖
 */
public abstract class Dungeon {

    public static final int SNAKE_ROAD = 2;

    protected final List<ZDungeon> zones = new ArrayList<>();
    protected int id;
    protected int type;
    protected int level;
    protected String name;
    protected long createdAt;
    protected int countDown;
    protected String title;
    protected boolean closed;
    protected boolean finish;

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    public boolean isClosed() { return closed; }
    public void setClosed(boolean closed) { this.closed = closed; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getCountDown() { return countDown; }
    public void setCountDown(int countDown) { this.countDown = countDown; }
    public int getType() { return type; }
    public void setType(int type) { this.type = type; }

    public Dungeon(int level) {
        createdAt = System.currentTimeMillis();
        setLevel(level);
        init();
    }

    protected abstract void init();

    public void addZone(ZDungeon zone) {
        synchronized (zones) {
            zones.add(zone);
        }
    }

    public void removeZone(ZDungeon zone) {
        synchronized (zones) {
            zones.remove(zone);
        }
    }

    public ZDungeon find(int mapID) {
        synchronized (zones) {
            for (ZDungeon zone : zones) {
                if (zone.map.mapId == mapID) {
                    return zone;
                }
            }
        }
        return null;
    }

    public void update() {
        if (countDown > 0) {
            countDown--;
            if (countDown == 0) {
                close();
            }
        }
    }

    public abstract void finish();

    public abstract void join(Player player);

    protected void setTime(int countDown) {
        this.countDown = countDown;
        synchronized (zones) {
            zones.forEach((z) -> {
                z.setTextTime();
            });
        }
    }

    public void close() {
        if (!closed) {
            closed = true;
            synchronized (zones) {
                zones.forEach((z) -> {
                    z.close();
                });
                zones.clear();
            }
        }
    }

    public void sendNotification(String text) {
        try {
            Message ms = new Message(Cmd.SERVER_MESSAGE);
            DataOutputStream ds = ms.writer();
            ds.writeUTF(text);
            ds.flush();
            sendMessage(ms);
            ms.cleanup();
        } catch (IOException ex) {
            Log.error(Dungeon.class, ex);
        }
    }

    public void sendMessage(Message ms) {
        synchronized (zones) {
            zones.forEach((zone) -> {
                Service.getInstance().sendMessAllPlayerInMap(zone, ms);
            });
        }
    }
}

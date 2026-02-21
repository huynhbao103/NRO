package nro.server;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @author outcast c-cute hột me 😳
 */
public class GameConfig {

    private boolean isOpenPrisonPlanet;
    private boolean isOpenSuperMarket;
    private String event;

    public boolean isOpenPrisonPlanet() { return this.isOpenPrisonPlanet; }
    public void setOpenPrisonPlanet(boolean openPrisonPlanet) { this.isOpenPrisonPlanet = openPrisonPlanet; }
    public boolean isOpenSuperMarket() { return this.isOpenSuperMarket; }
    public void setOpenSuperMarket(boolean openSuperMarket) { this.isOpenSuperMarket = openSuperMarket; }
    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }
    public GameConfig() {
        load();
    }

    public void load() {
        Properties properties = new Properties();
        try {
            java.io.File f = new java.io.File("resources/config/game.properties");
            if (!f.exists()) {
                System.out.println("[GameConfig]: resources/config/game.properties not found, using defaults.");
                isOpenPrisonPlanet = true;
                isOpenSuperMarket = true;
                event = "0";
                return;
            }
            properties.load(new FileInputStream(f));
            properties.forEach((key, value) -> {
                System.out.println("[GameConfig]: " + key + " : " + value);
            });
            isOpenPrisonPlanet = Boolean.parseBoolean(properties.getProperty("open.prisonplanet", "true"));
            isOpenSuperMarket = Boolean.parseBoolean(properties.getProperty("open.supermarket", "true"));
            String ev = properties.getProperty("event");
            event = (ev != null && !ev.isEmpty()) ? ev : "0";
        } catch (IOException e) {
            System.err.println("[GameConfig]: Error loading game.properties - " + e.getMessage());
            isOpenPrisonPlanet = true;
            isOpenSuperMarket = true;
            event = "0";
        }
    }
}

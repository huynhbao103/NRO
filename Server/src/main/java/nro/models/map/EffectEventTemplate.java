package nro.models.map;

/**
 * @author outcast c-cute hột me 😳
 */
public class EffectEventTemplate {
    private int mapId;
    private int eventId;
    private int effId;
    private int layer;
    private int x;
    private int y;
    private int loop;
    private int delay;

    public EffectEventTemplate() {}

    public EffectEventTemplate(int mapId, int eventId, int effId, int layer, int x, int y, int loop, int delay) {
        this.mapId = mapId;
        this.eventId = eventId;
        this.effId = effId;
        this.layer = layer;
        this.x = x;
        this.y = y;
        this.loop = loop;
        this.delay = delay;
    }

    public static EffectEventTemplateBuilder builder() {
        return new EffectEventTemplateBuilder();
    }

    public int getMapId() { return mapId; }
    public int getEventId() { return eventId; }
    public int getEffId() { return effId; }
    public int getLayer() { return layer; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getLoop() { return loop; }
    public int getDelay() { return delay; }

    public static class EffectEventTemplateBuilder {
        private int mapId;
        private int eventId;
        private int effId;
        private int layer;
        private int x;
        private int y;
        private int loop;
        private int delay;

        public EffectEventTemplateBuilder mapId(int mapId) { this.mapId = mapId; return this; }
        public EffectEventTemplateBuilder eventId(int eventId) { this.eventId = eventId; return this; }
        public EffectEventTemplateBuilder effId(int effId) { this.effId = effId; return this; }
        public EffectEventTemplateBuilder layer(int layer) { this.layer = layer; return this; }
        public EffectEventTemplateBuilder x(int x) { this.x = x; return this; }
        public EffectEventTemplateBuilder y(int y) { this.y = y; return this; }
        public EffectEventTemplateBuilder loop(int loop) { this.loop = loop; return this; }
        public EffectEventTemplateBuilder delay(int delay) { this.delay = delay; return this; }

        public EffectEventTemplate build() {
            return new EffectEventTemplate(mapId, eventId, effId, layer, x, y, loop, delay);
        }
    }
}

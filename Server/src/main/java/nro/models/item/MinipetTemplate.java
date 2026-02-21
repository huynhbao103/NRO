package nro.models.item;

public class MinipetTemplate {
    private int id;
    private short head;
    private short body;
    private short leg;

    public MinipetTemplate(int id, short head, short body, short leg) {
        this.id = id;
        this.head = head;
        this.body = body;
        this.leg = leg;
    }

    public int getId() {
        return id;
    }

    public short getHead() {
        return head;
    }

    public short getBody() {
        return body;
    }

    public short getLeg() {
        return leg;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setHead(short head) {
        this.head = head;
    }

    public void setBody(short body) {
        this.body = body;
    }

    public void setLeg(short leg) {
        this.leg = leg;
    }
}

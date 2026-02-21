package nro.models.player;

/**
 * @author outcast c-cute hột me 😳
 */
public class PlayerEvent {
    private boolean isUseQuanHoa;
    private boolean isUseBonTam;
    private int diemTichLuy;
    private int mocNapDaNhan;
    private int eventPoint;
    private Player player;
    private boolean cookingChungCake;
    private int timeCookChungCake;
    private boolean cookingTetCake;
    private int timeCookTetCake;
    private boolean receivedLuckyMoney;

    public int getEventPoint() { return eventPoint; }
    public void setEventPoint(int eventPoint) { this.eventPoint = eventPoint; }
    public int getMocNapDaNhan() { return mocNapDaNhan; }
    public void setMocNapDaNhan(int mocNapDaNhan) { this.mocNapDaNhan = mocNapDaNhan; }
    public boolean isCookingChungCake() { return cookingChungCake; }
    public void setCookingChungCake(boolean cookingChungCake) { this.cookingChungCake = cookingChungCake; }
    public int getTimeCookChungCake() { return timeCookChungCake; }
    public boolean isCookingTetCake() { return cookingTetCake; }
    public void setCookingTetCake(boolean cookingTetCake) { this.cookingTetCake = cookingTetCake; }
    public int getTimeCookTetCake() { return timeCookTetCake; }
    public boolean isReceivedLuckyMoney() { return receivedLuckyMoney; }
    public void setReceivedLuckyMoney(boolean receivedLuckyMoney) { this.receivedLuckyMoney = receivedLuckyMoney; }
    
    public int luotNhanNgocMienPhi = 1;
    public int luotNhanBuaMienPhi = 1;
    
    public PlayerEvent(Player player) {
        this.player = player;
    }

    public void setTimeCookChungCake(int sec) {
        timeCookChungCake += sec;
    }

    public void setTimeCookTetCake(int sec) {
        timeCookTetCake += sec;
    }

    public void addEventPoint(int num) {
        eventPoint += num;
    }

    public void subEventPoint(int num) {
        eventPoint -= num;
    }

    public void update() {
        if (timeCookChungCake > 0) {
            timeCookChungCake--;
        }
        if (timeCookTetCake > 0) {
            timeCookTetCake--;
        }
    }

}

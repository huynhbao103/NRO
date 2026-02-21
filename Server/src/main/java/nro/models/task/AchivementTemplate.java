package nro.models.task;

/**
 * @author outcast c-cute hột me 😳
 */
public class AchivementTemplate {

    private int id;
    private String name;
    private String detail;
    private int money;
    private int maxCount;

    public AchivementTemplate(int id, String name, String detail, int money, int maxCount) {
        this.id = id;
        this.name = name;
        this.detail = detail;
        this.money = money;
        this.maxCount = maxCount;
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

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public int getMaxCount() {
        return maxCount;
    }

    public void setMaxCount(int maxCount) {
        this.maxCount = maxCount;
    }
}

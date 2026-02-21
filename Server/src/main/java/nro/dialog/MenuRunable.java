package nro.dialog;

/**
 * @author outcast c-cute hột me 😳
 */
public abstract class MenuRunable implements Runnable {
    private int indexSelected;

    public int getIndexSelected() { return indexSelected; }
    public void setIndexSelected(int indexSelected) { this.indexSelected = indexSelected; }
}

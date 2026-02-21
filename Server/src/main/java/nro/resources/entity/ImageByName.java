/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nro.resources.entity;

/**
 *
 * @author 💖 baoooooo 💖
 */
public class ImageByName {

    private String filename;
    private int nFame;

    public ImageByName() {}

    public ImageByName(String filename, int nFame) {
        this.filename = filename;
        this.nFame = nFame;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public int getnFame() {
        return nFame;
    }

    public void setnFame(int nFame) {
        this.nFame = nFame;
    }

    public static ImageByNameBuilder builder() {
        return new ImageByNameBuilder();
    }

    public static class ImageByNameBuilder {
        private String filename;
        private int nFame;

        public ImageByNameBuilder filename(String filename) {
            this.filename = filename;
            return this;
        }

        public ImageByNameBuilder nFame(int nFame) {
            this.nFame = nFame;
            return this;
        }

        public ImageByName build() {
            return new ImageByName(filename, nFame);
        }
    }
}

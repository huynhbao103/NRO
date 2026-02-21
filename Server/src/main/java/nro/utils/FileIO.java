package nro.utils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import nro.server.Manager;
import nro.server.ServerManager;

public class FileIO {

    private static final Map<String, byte[]> CACHE = new HashMap<String, byte[]>();

    public static byte[] readFile(String url) {
        try {
            byte[] ab = CACHE.get(url);
            if (ab == null) {
                File f = new File(url);
                if (!f.exists()) {
                    return null;
                }
                int len = (int) f.length();
                try (FileInputStream fis = new FileInputStream(f)) {
                    ab = new byte[len];
                    int off = 0;
                    while (off < len) {
                        int n = fis.read(ab, off, len - off);
                        if (n <= 0) break;
                        off += n;
                    }
                }
                CACHE.put(url, ab);
            }
            return ab;
        } catch (IOException e) {
            // if(Manager.debug) System.out.println("khong tim thay file: " + url);
        }
        return null;
    }

//    public static void main(String[] args) {
//        long st = System.currentTimeMillis();
//        for(int i = 0; i < 100; i++){
//            readFile("resources/data/nro/icon/x1/" + i+".png");
//        }
//        System.out.println(System.currentTimeMillis()-st);
//    }
    
    public static ByteArrayOutputStream loadFile(String url) {
        try (FileInputStream openFileInput = new FileInputStream(url)) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            int read;
            while ((read = openFileInput.read(bArr)) != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            }
            return byteArrayOutputStream;
        } catch (IOException e) {
            return null;
        }
    }

    public static void writeFile(String url, byte[] ab) {
        if (ab == null) return;
        try (FileOutputStream fos = new FileOutputStream(url)) {
            fos.write(ab);
            fos.flush();
        } catch (IOException e) {
        }
    }

//    public static void main(String[] args) {
//        try {
//            DataInputStream dis = new DataInputStream(new FileInputStream("data/map/temp/48"));
//            dis.readByte();
//            int tmw, tmh;
//            System.out.println("tmw: " + (tmw = dis.readByte()));
//            System.out.println("tmh: " + (tmh = dis.readByte()));
//            for (int i = 0; i < tmh; i++) {
//                for (int j = 0; j < tmw; j++) {
//                    String text = dis.readByte() + "";
//                    System.out.print(text + (text.length() == 1 ? "  " : " "));
//                }
//                System.out.println();
//            }
//        } catch (Exception e) {
//        }
//    }
}

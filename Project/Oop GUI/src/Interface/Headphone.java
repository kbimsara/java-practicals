package Interface;

public class Headphone {

    String name = "JBL";
    String port = "Type C";
    String[] controls = {"power", "volum", "skip", "play/pause"};
    String color = "Red";
    
    static String p = null;
    static boolean power = false;
    static int volum = 0;

    public static void poweroff() {
        power = false;
    }

    public static void poweron() {
        power = true;
    }

    public static void volup() {
        volum++;
    }

    public static void voldown() {
        volum--;
    }

    public static void play() {
        p = "Play";
    }

    public static void pause() {
        p = "Pause";
    }

}

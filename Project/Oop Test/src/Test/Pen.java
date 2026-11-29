package Test;

public class Pen {

    String color = "Blue";
    String type = "Gel";
    String brand = "Atles";
    int point = 10;

    static boolean clicked = false;

    public static void click() {
        clicked = true;
    }
    public static void unclick() {
        clicked = false;
    }

}

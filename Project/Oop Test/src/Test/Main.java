package Test;

public class Main {

    public static void main(String[] args) {
        //GetPen();
        getHeadphone();
    }

    public static void getPen() {

        Pen p = new Pen();
        System.out.println(p.brand);
        System.out.println(p.color);
        System.out.println(p.point);
        System.out.println(p.type);

        System.out.println(Pen.clicked);
        Pen.click();
        System.out.println(Pen.clicked);
    }

    public static void getHeadphone() {

        Headphone a = new Headphone();
        System.out.println(a.color);
        System.out.println(a.controls[0]);
        System.out.println(a.controls[1]);
        System.out.println(a.controls[2]);
        System.out.println(a.controls[3]);
        System.out.println(a.name);
        System.out.println(a.port);

    }

}

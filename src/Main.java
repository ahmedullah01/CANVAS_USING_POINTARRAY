
public class Main {
    public static void main(String[] args) {
//point p1 = new point(300,500);
//point p2 = new point(50,100);
//        point p3 = new point(400,700);
//        point p4 = new point(500,250);
//Display_triangle t1 = new Display_triangle();
//t1.add(p1,p2);
//t1.add(p3,p4);
//t1.Display();


        Display_triangle t1 = new Display_triangle();
        Pen dollar = new Pen(t1);

        dollar.moveTo(new point(200,100));
        dollar.lineTo(new point(220,180));
        dollar.lineTo(new point(300,180));
        dollar.lineTo(new point(240,220));
        dollar.lineTo(new point(260,300));
        dollar.lineTo(new point(200,250));
        dollar.lineTo(new point(140,300));
        dollar.lineTo(new point(160,220));
        dollar.lineTo(new point(100,180));
        dollar.lineTo(new point(180,180));
        dollar.lineTo(new point(200,100));

t1.Display();
        }
    }
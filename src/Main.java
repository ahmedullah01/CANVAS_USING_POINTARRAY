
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



point p1 = new point(300,500);
point p2 = new point(250,800);
Display_triangle t1 = new Display_triangle();
        Pen picasso = new Pen(p1 , t1);
        picasso.lineTo(p2);
t1.Display();
        }
    }
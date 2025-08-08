import javax.sound.sampled.Line;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Display_triangle {
    line line;

    ArrayList<line> lines = new ArrayList<>();
    public void add(point p1 , point p2){
        lines.add(new line(p1,p2));
    }
public void Display(){

    JFrame frame = new JFrame("LINES BY AHMEDULLAH");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    frame.setSize(1000 ,1000);
    frame.setLocationRelativeTo(null);

    JPanel panel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.GREEN);

            for(int  i = 0 ; i < lines.size() ; i++) {
                 line =  lines.get(i);
                g.drawLine(line.start.x, line.start.y, line.end.x, line.end.y);
            }

        }
    };
    frame.add(panel);
    frame.setVisible(true);
}


}

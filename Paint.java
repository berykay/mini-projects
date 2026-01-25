
import java.awt.*;
import javax.swing.*;


public class Paint {
	JFrame frame = new JFrame();
	PaintPanel panel = new PaintPanel();
	CizimPaneli panel2 = new CizimPaneli(panel);
	public Paint() {
		frame.setSize(500,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setTitle("Paint");
		frame.setLayout(new BorderLayout());
		frame.add(panel,BorderLayout.NORTH);
		frame.add(panel2);
		frame.setVisible(true);
	}
	
	

}


import javax.swing.*;


import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Soru1 {
	
	
	
	public static void main(String[] args) {
		new AnaEkran();
		
	}
}

class AnaEkran {
	JFrame frame = new JFrame();
	OyunPaneli panel1 = new OyunPaneli();
	

	
	
	
	
	public AnaEkran() {
		frame.setSize(500+16, 500 +39);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setTitle("Buyuk Odev 4");
		frame.addKeyListener(new Keyboard());
		frame.add(panel1);
		frame.setVisible(true);
	}
	
	

	
	
		
	
	
	class Keyboard implements KeyListener{
		int i=0;
		boolean b=true;
		OyunPaneli.Oyuncu o1 = panel1.o1;
		
		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
		
		

		@Override
		public void keyPressed(KeyEvent e) {
			int key = e.getKeyCode();
			
			
			if (b) {
				b=false;
				if (key == KeyEvent.VK_UP) {
					if(o1.konumY>0) {
						o1.konumY-=10;
						o1.setLocation(o1.konumX, o1.konumY);
					}
					if(i++==0)
						panel1.rakipHareket();

					
				}
				else if (key == KeyEvent.VK_DOWN) {
					if(o1.konumY<490) {
						o1.konumY+=10;
						o1.setLocation(o1.konumX, o1.konumY);
					}
					if(i++==0)
						panel1.rakipHareket();
				}
				else if (key == KeyEvent.VK_LEFT) {
					if(o1.konumX>0) {
						o1.konumX-=10;
						o1.setLocation(o1.konumX, o1.konumY);
					}
					if(i++==0)
						panel1.rakipHareket();
				}
				else if (key == KeyEvent.VK_RIGHT) {
					if(o1.konumX<490) {
						o1.konumX+=10;
						o1.setLocation(o1.konumX, o1.konumY);
					}
					if(i++==0)
						panel1.rakipHareket();
				}
			}
			
		}

		@Override
		public void keyReleased(KeyEvent e) {
			// TODO Auto-generated method stub
			b=true;
		}
		
	}
	
	
	

	
}

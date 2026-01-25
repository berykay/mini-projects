
import javax.swing.*;
import javax.swing.event.MouseInputListener;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.concurrent.locks.ReentrantLock;



public class OyunPaneli extends JPanel {
	
	int time=0;
	int i=0;
	boolean check=true;
	
	JPanel oyunSonu = new JPanel();
	{
		oyunSonu.setLayout(new BorderLayout());
		oyunSonu.setBackground(Color.GRAY);
		oyunSonu.setBounds(150, 150, 200, 200);
		
		oyunSonu.setVisible(false);
	}
	
	ReentrantLock lock = new ReentrantLock();
	Oyuncu o1 = new Oyuncu(0,Color.BLACK,240,240);
	Oyuncu o2 = new Oyuncu(50,Color.BLUE,490,0);
	Oyuncu o3 = new Oyuncu(70,Color.GREEN,490,490);
	Oyuncu o4 = new Oyuncu(100,Color.RED,0,0);
	Oyuncu o5 = new Oyuncu(125,Color.ORANGE,0,490);

	Thread t1 = new Thread(o2);
	Thread t2 = new Thread(o3);
	Thread t3 = new Thread(o4);
	Thread t4 = new Thread(o5);
	Thread t5 = new Thread(new OyunSonu());
	
	public class OyunSonu extends JPanel implements Runnable{

		@Override
		public void run() {
			while (check) {
				try {
					Thread.sleep(1000);
					time+=1;
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
			JLabel jl = new JLabel("Skorunuz: "+time,JLabel.CENTER);
			jl.setFont(new Font("Standart", Font.BOLD,15));
			oyunSonu.add(jl,BorderLayout.CENTER);
			JButton jb = new JButton("Kapat");
			jb.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					// TODO Auto-generated method stub
					System.exit(0);
				}
			});
			jb.setBackground(Color.WHITE);
			jb.setFocusable(false);
			oyunSonu.add(jb,BorderLayout.PAGE_END);
			oyunSonu.setVisible(true);
			
		}
			
		
		
	}
	
	
	public class Oyuncu extends JPanel implements Runnable{
		int hiz;
		int boyut=10;
		int konumX;
		int konumY;

		Oyuncu(int hiz, Color renk, int konumX, int konumY){
			this.hiz=hiz;
			this.setBackground(renk);
			this.konumX=konumX;
			this.konumY=konumY;
			this.setBounds(konumX, konumY, boyut, boyut);
		}	
		public void run() {
			sira();
			
			
		}	
		
		private void sira() {

			
			
			while  (check){
				

				if(check)
					check = !(this.konumX==o1.konumX && this.konumY==o1.konumY);
				if(!check) {
					break;
				}
				try {
					
					if (hiz==500 || hiz==1250)
						konumDegisOnceX();
					else
						konumDegisOnceY();
					Thread.sleep(hiz);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		private void konumDegisOnceX() {
			if(this.konumX!=o1.konumX) {
				konumX= (konumX>o1.konumX)? konumX-10:konumX+10;
				setLocation(konumX, konumY);
			}
			else if(this.konumY!=o1.konumY) {
				konumY= (konumY>o1.konumY)? konumY-10:konumY+10;
				setLocation(konumX, konumY);
			}
		}
		
		private void konumDegisOnceY() {
			if(this.konumY!=o1.konumY) {
				konumY= (konumY>o1.konumY)? konumY-10:konumY+10;
				setLocation(konumX, konumY);
			}
			else if(this.konumX!=o1.konumX) {
				konumX= (konumX>o1.konumX)? konumX-10:konumX+10;
				setLocation(konumX, konumY);
			}
		}
		
	}
	
	
	
	public void rakipHareket() {
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	
	}
	
	
	
	
	
	public OyunPaneli(){
		
		
		setLayout(null);
		
		setBackground(Color.PINK);

		add(o1);
		add(o2);
		add(o3);
		add(o4);
		add(o5);
		add(oyunSonu);
		
	}
	

	
	

}

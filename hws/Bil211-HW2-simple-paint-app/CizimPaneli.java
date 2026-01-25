
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;
import java.util.*;

import javax.swing.*;
import javax.swing.event.MouseInputListener;



public class CizimPaneli extends JPanel implements MouseInputListener{
	PaintPanel p = null;
	public ArrayList<Integer> rectangle = new ArrayList<>();
	public ArrayList<Color> rectangleColors = new ArrayList<>();
	public  ArrayList<ArrayList<Line2D>> line = new ArrayList<ArrayList<Line2D>>();
	public  ArrayList<Color> lineColors = new ArrayList<>();
	public  ArrayList<Point> point = new ArrayList<>();
	public ArrayList<Integer> noktaCizim = new ArrayList<>();
	public ArrayList<Color> noktaCizimRenk = new ArrayList<>();
	public ArrayList<Integer> sira = new ArrayList<>();
	boolean tasimaIslemi=false;
	int en=0;
	int boy=0;
	int ilkX=0;
	int ilkY=0;
	Color c=null;
	int adetUc=0;
	
	int x=0;
	int y=0;
	int curX=0;
	int curY=0;
	boolean clicked=false;
	boolean dragged=false;
	
	
	CizimPaneli(PaintPanel p){
		this.p=p;
		addMouseMotionListener(this);
		addMouseListener(this);
	}
	
	public void paint(Graphics g) {
		super.paint(g);
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D)g;
		if (line.size()>0 || noktaCizim.size()>0 || rectangle.size()>0) {
			eskiCizimler(g2d);
		}
		if(!p.tasiBoolean)
			g2d.setColor(p.renk);
		if(p.cizimBoolean && clicked) {
			clicked=false;
			sira.add(1);
			noktaCizim.add(x);
			noktaCizim.add(y);
			noktaCizimRenk.add(p.renk);
			g2d.setColor(p.renk);
			g2d.fillOval(x,y,4,4);
		}
		else if(p.dikdortgenBoolean && clicked) {
			g2d.setColor(p.renk);
			g2d.fillOval(x,y,4,4);
			sira.add(3);
			rectangle.add(x);
			rectangle.add(y);
			rectangle.add(2);
			rectangle.add(2);
			rectangleColors.add(p.renk);
		}
		else if (p.cizimBoolean && dragged) {
			dragged=false;
			sira.add(2);
			ArrayList<Line2D> cizgi = new ArrayList<>();
			for (int i = 1; i < point.size(); i++) {
				Point ilk =point.get(i-1);
				Point iki = point.get(i);
		        cizgi.add(new Line2D.Float(ilk,iki));
			}
			line.add(cizgi);
			lineColors.add(p.renk);
			
		}
		
		else if (p.dikdortgenBoolean ) {
			
			g2d.setColor(p.renk);
			g2d.fillRect(Math.min(x, curX), Math.min(y, curY), Math.abs(x-curX), Math.abs(y-curY));
		}
		else if (p.tasiBoolean) {
			g2d.setColor(c);
			g2d.fillRect(x, y, curX, curY);
		}
		
	}
	
	public void eskiCizimler(Graphics2D g2d) {
		int x=0;
		int y=0;
		int z=0;
		
		for (int i=0; i<sira.size(); i++) {
			if (sira.get(i)==1) {
				noktaKoyma(g2d,x);
				x+=2;
			}
			else if (sira.get(i)==2)
				cizgiCizim(g2d,y++);
			else if (sira.get(i)==3) {
				dikdortgenCizim(g2d, z);
				z+=4;
			}
		}
		
		
	}
	
	public void noktaKoyma(Graphics2D g2d, int i) {
		g2d.setColor(noktaCizimRenk.get(i/2));
		g2d.fillOval(noktaCizim.get(i),noktaCizim.get(i+1),4,4);
	}
	
	public void cizgiCizim(Graphics2D g2d, int i) {
		for (int j=0; line.get(i).size()>j; j++) {
			g2d.setColor(lineColors.get(i));
			g2d.draw(line.get(i).get(j));
			
		}
	}
	
	public void dikdortgenCizim(Graphics2D g2d, int i) {
		g2d.setColor(rectangleColors.get(i/4));
		g2d.fillRect(rectangle.get(i), rectangle.get(i+1), rectangle.get(i+2), rectangle.get(i+3));
		
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		clicked=true;
		if(p.cizimBoolean || p.dikdortgenBoolean) {
			this.x=e.getX();
			this.y=e.getY();
			repaint();
		}
		else if (p.tasiBoolean) {
			repaint();
		}
		
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if(!p.tasiBoolean) {
			this.x=e.getX();
			this.y=e.getY();
		}
		
		else if (p.tasiBoolean) {
			if(rectangle.size()>0)
				for(int i=rectangle.size()-1; i>0 ; i-=4)
					if(e.getX()>=rectangle.get(i-3) && e.getX()<= rectangle.get(i-1)+rectangle.get(i-3))
						if(e.getY()>=rectangle.get(i-2) && e.getY()<= rectangle.get(i)+rectangle.get(i-2)) {
							en=rectangle.get(i-1);
							boy=rectangle.get(i);
							ilkX=e.getX()-rectangle.get(i-3);
							ilkY=e.getY()-rectangle.get(i-2);
							rectangle.remove(i-3);
							rectangle.remove(i-3);
							rectangle.remove(i-3);
							rectangle.remove(i-3);
							tasimaIslemi=true;
							adetUc=0;
							
							sira.remove(sira.lastIndexOf(3));
							
							c = rectangleColors.get(i/4);
							rectangleColors.remove(i/4);
							rectangleColors.add(c);
							x=e.getX()-ilkX;
							y=e.getY()-ilkY;
							curX=en;
							curY=boy;
							break;
						}
							
				
		}
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		point.clear();
		if(p.dikdortgenBoolean && dragged) {
			sira.add(3);
			rectangle.add(Math.min(x, curX));
			rectangle.add(Math.min(y, curY));
			rectangle.add(Math.abs(x-curX));
			rectangle.add(Math.abs(y-curY));
			rectangleColors.add(p.renk);
			dragged=false;
		}
		else if(p.tasiBoolean && tasimaIslemi) {
			sira.add(3);
			rectangle.add(x);
			rectangle.add(y);
			rectangle.add(curX);
			rectangle.add(curY);
			tasimaIslemi=false;
		}
		clicked=false;
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		dragged=true;
		if(p.cizimBoolean) {
			point.add(e.getPoint());
			repaint();
		}
		else if(p.dikdortgenBoolean) {
			curX=e.getX();
			curY=e.getY();
			repaint();
		}
		else if(p.tasiBoolean && tasimaIslemi) {
			x=e.getX()-ilkX;
			y=e.getY()-ilkY;
			curX=en;
			curY=boy;
			repaint();
		}
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		
	}


}

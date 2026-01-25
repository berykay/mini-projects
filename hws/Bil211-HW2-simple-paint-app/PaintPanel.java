
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.*;

public class PaintPanel extends JPanel{
	public boolean cizimBoolean = true;
	boolean dikdortgenBoolean = false;
	boolean tasiBoolean = false;
	
	Color renk=Color.BLACK;
	
	JButton cizimButonu = new JButton("Cizim");
	JButton dikdortgenButonu = new JButton("Dikdortgen");
	JButton tasiButonu = new JButton("Tasi");
	JButton gorunmezButon = new JButton("       ");
	{
		cizimButonu.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
		cizimButonu.setBackground(Color.CYAN);
		cizimButonu.addActionListener((e)->{
			cizimBoolean=true;
			dikdortgenBoolean=false;
			tasiBoolean=false;
			cizimButonu.setBackground(Color.CYAN);
			dikdortgenButonu.setBackground(Color.LIGHT_GRAY);
			tasiButonu.setBackground(Color.LIGHT_GRAY);
		});
		
		dikdortgenButonu.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
		dikdortgenButonu.setBackground(Color.LIGHT_GRAY);
		dikdortgenButonu.addActionListener((e)->{
			cizimBoolean=false;
			dikdortgenBoolean=true;
			tasiBoolean=false;
			cizimButonu.setBackground(Color.LIGHT_GRAY);
			dikdortgenButonu.setBackground(Color.CYAN);
			tasiButonu.setBackground(Color.LIGHT_GRAY);
		});
		
		tasiButonu.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.BLACK));
		tasiButonu.setBackground(Color.LIGHT_GRAY);
		tasiButonu.addActionListener((e)->{
			cizimBoolean=false;
			dikdortgenBoolean=false;
			tasiBoolean=true;
			cizimButonu.setBackground(Color.LIGHT_GRAY);
			dikdortgenButonu.setBackground(Color.LIGHT_GRAY);
			tasiButonu.setBackground(Color.CYAN);
		});
		
		gorunmezButon.setVisible(false);
	}
	
	JPanel siyahRenk = new JPanel();
	JPanel yesilRenk = new JPanel();
	JPanel maviRenk = new JPanel();
	{
		siyahRenk.setBackground(Color.BLACK);
		siyahRenk.addMouseListener(new MouseAdapter() {
			public void  mouseClicked(MouseEvent m) {
				siyahRenk.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.RED));
				yesilRenk.setBorder(null);
				maviRenk.setBorder(null);
				renk = Color.BLACK;
			}
		});
		
		yesilRenk.setBackground(Color.GREEN);
		yesilRenk.addMouseListener(new MouseAdapter() {
			public void  mouseClicked(MouseEvent m) {
				yesilRenk.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.RED));
				siyahRenk.setBorder(null);
				maviRenk.setBorder(null);
				renk = Color.GREEN;
			}
		});
		
		maviRenk.setBackground(Color.BLUE);
		maviRenk.addMouseListener(new MouseAdapter() {
			public void  mouseClicked(MouseEvent m) {
				maviRenk.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.RED));
				siyahRenk.setBorder(null);
				yesilRenk.setBorder(null);
				renk = Color.BLUE;
			}
		});
		
		
		siyahRenk.setBorder(BorderFactory.createMatteBorder(4, 4, 4, 4, Color.RED));
		
		
	}
	
	BorderLayout myLayout = new BorderLayout();
	GridLayout myLayout2 = new GridLayout(1,4,10,10);
	JPanel solUst = new JPanel(myLayout);
	JPanel sagUst = new JPanel(myLayout2);
	{
		myLayout.setHgap(10);
		myLayout2.setHgap(10);
		
		solUst.setBackground(Color.LIGHT_GRAY);
		solUst.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
		solUst.add(cizimButonu,BorderLayout.WEST);
		solUst.add(dikdortgenButonu,BorderLayout.CENTER);
		solUst.add(tasiButonu,BorderLayout.EAST);
		
		sagUst.setLayout(myLayout2);
		sagUst.setBackground(Color.LIGHT_GRAY);
		sagUst.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
		sagUst.add(gorunmezButon);
		sagUst.add(siyahRenk);
		sagUst.add(yesilRenk);
		sagUst.add(maviRenk);
		
	}
	
	public PaintPanel() {
		setLayout(new BorderLayout());
		setBackground(Color.LIGHT_GRAY);
		add(solUst,BorderLayout.WEST);
		add(sagUst,BorderLayout.EAST);
	}
	
	
}




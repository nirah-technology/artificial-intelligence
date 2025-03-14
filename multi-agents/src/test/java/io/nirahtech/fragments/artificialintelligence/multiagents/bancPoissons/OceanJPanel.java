package io.nirahtech.fragments.artificialintelligence.multiagents.bancPoissons;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JPanel;

// L'affichage de notre simulation
public class OceanJPanel extends JPanel implements MouseListener, PropertyChangeListener {
    protected Ocean ocean;
    protected Timer timer;
    
    public OceanJPanel() {
        this.setBackground(new Color(150, 255, 255));
        this.addMouseListener(this);
    }
    
    public void Lancer() {
        ocean = new Ocean(500, this.getWidth(), getHeight());
        ocean.AjouterChangeListener(this);
        TimerTask tache = new TimerTask() {
            @Override
            public void run() {
                ocean.MiseAJourOcean();
            }
        };
        timer = new Timer();
        timer.scheduleAtFixedRate(tache, 0, 15);
    }

    protected void DessinerPoisson(Poisson p, Graphics g) {
        g.drawLine((int) p.posX, (int) p.posY, (int) (p.posX - 10 * p.vitesseX), (int) (p.posY - 10 * p.vitesseY));
    }
    
    protected void DessinerObstacle(ZoneAEviter o, Graphics g) {
        g.drawOval((int) (o.posX - o.rayon), (int) (o.posY - o.rayon), (int) o.rayon * 2, (int) o.rayon * 2);
    }
    
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        this.repaint();
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Poisson p : ocean.poissons) {
            DessinerPoisson(p, g);
        }
        for (ZoneAEviter o : ocean.obstacles) {
            DessinerObstacle(o, g);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        ocean.AjouterObstacle(e.getX(), e.getY(), 10);
    }

    @Override
    public void mousePressed(MouseEvent e) {}
    @Override
    public void mouseReleased(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}

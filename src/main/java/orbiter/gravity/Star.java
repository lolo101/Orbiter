/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package orbiter.gravity;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.geom.Rectangle2D;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Star extends Planet {
	
	private static final Color TRANS = new Color(0, true);
	
	private final float mag;
	
	public Star(double mass, double[] p, double[] v, Color c, float radius, float mag) {
		super(mass, p, v, c, radius);
		this.mag = mag;
	}
	
	@Override
	public void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		float corona = mag * radius;
		g2.setPaint(new RadialGradientPaint(.0f, .0f, corona,
				new float[]{1.0f / mag, 1.0f},
				new Color[]{color, TRANS}));
		g2.translate(coords[0][0], coords[0][1]);
		g2.fill(new Rectangle2D.Float(-corona, -corona, 2 * corona, 2 * corona));
		super.paint(g);
	}
}

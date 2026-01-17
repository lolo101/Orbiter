package orbiter.gravity;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import orbiter.model.Body;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Planet extends Body {

	private static final double G = 1.0;

	private static final int PLOT_PERIOD = 20;

	private int plotValue;

	private final List<Point2D> plots = new ArrayList<>();

	protected final double mass;

	protected final Color color;

	protected final float radius;

	public Planet(double mass, double[] p, double[] v, Color c, float radius) {
		super(p, v);
		this.mass = mass;
		this.color = c;
		this.radius = radius;
	}

	@Override
	public void paint(Graphics g) {
		Point2D position = new Point2D.Double(coords[0][0], coords[0][1]);
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setColor(color);
                plots.forEach(plot -> g2.draw(new Line2D.Double(plot, plot)));
		// add new plot
		if (++plotValue % PLOT_PERIOD == 0) {
			plots.add(position);
		}
		g2.translate(position.getX(), position.getY());
		// display planet
		g2.fill(new Ellipse2D.Float(-radius, -radius, 2 * radius, 2 * radius));

		// velocity
		g2.setPaint(Color.BLUE);
		g2.draw(new Line2D.Double(.0, .0, 10.0 * coords[1][0], 10.0 * coords[1][1]));
		// accel
		g2.setPaint(Color.RED);
		g2.draw(new Line2D.Double(.0, .0, 10.0 * coords[2][0], 10.0 * coords[2][1]));
		g2.dispose();
	}

	@Override
	protected void interact(List<Body> others) {
		int dimension = coords[0].length;
		Arrays.fill(coords[2], 0.0);
                others.stream().filter(o -> o != this).map(o -> (Planet) o).forEach(other -> {
                    double d = 0.0;
                    // calculate d²...
                    for (int dim = 0; dim < dimension; ++dim) {
                        double dx = other.coords[0][dim] - coords[0][dim];
                        // d(1)
    //			d += Math.abs(dx);
                        // d(2)
                        d += dx * dx;
                        // d(inf)
    //			d = Math.max(d, Math.abs(dx));
                    }
                    //...and take square root
                    d = Math.sqrt(d);

                    for (int dim = 0; dim < dimension; ++dim) {
                        double dx = other.coords[0][dim] - coords[0][dim];
                        coords[2][dim] += G * other.mass * dx / (d * d * d);
                    }
                });
	}
}

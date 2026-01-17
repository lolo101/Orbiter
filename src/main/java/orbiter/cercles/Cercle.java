package orbiter.cercles;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.Ellipse2D;
import java.util.Arrays;
import java.util.List;
import orbiter.model.Body;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Cercle extends Body {

	private final double radius;

	public Cercle(double[] p, double[] v, double radius) {
		super(p, v);
		this.radius = radius;
	}

	@Override
	protected void interact(List<Body> others) {
		int dimension = coords[0].length;
		Arrays.fill(coords[2], 0.0);
		others.stream().filter(o -> o != this).map(o -> (Cercle) o).forEach(other -> {
                        double d = 0.0;
                        // calculate d²...
                        for (int dim = 0; dim < dimension; ++dim) {
                                double dx = other.coords[0][dim] - coords[0][dim];
                                d += dx * dx;
                        }
                        //...and take square root
                        d = Math.sqrt(d);

                        // vect(da/dt) = k * vect(d) - (1/d) * vect(d)
                        for (int dim = 0; dim < dimension; ++dim) {
                                double dx = other.coords[0][dim] - coords[0][dim];
                                coords[2][dim] += (0.01 * dx) - (dx / d);
                        }
		});
                // Fluid friction
		for (int dim = 0; dim < dimension; ++dim) {
			coords[2][dim] -= 0.1 * coords[1][dim];
		}
	}

	@Override
	protected void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();

		Rectangle bounds = g2.getClipBounds();
		if (coords[0][0] - radius < bounds.getX()) {
			coords[0][0] += 2 * (bounds.getX() - coords[0][0] + radius);
			coords[1][0] = -coords[1][0];
		}
		if (coords[0][0] + radius > bounds.getX() + bounds.getWidth()) {
			coords[0][0] -= 2 * (coords[0][0] + radius - bounds.getX() - bounds.getWidth());
			coords[1][0] = -coords[1][0];
		}
		if (coords[0][1] - radius < bounds.getY()) {
			coords[0][1] += 2 * (bounds.getY() - coords[0][1] + radius);
			coords[1][1] = -coords[1][1];
		}
		if (coords[0][1] + radius > bounds.getY() + bounds.getHeight()) {
			coords[0][1] -= 2 * (coords[0][1] + radius - bounds.getY() - bounds.getHeight());
			coords[1][1] = -coords[1][1];
		}

		g2.translate(coords[0][0], coords[0][1]);
		g2.draw(new Ellipse2D.Double(-radius, -radius, 2 * radius, 2 * radius));
		g2.dispose();
	}
}

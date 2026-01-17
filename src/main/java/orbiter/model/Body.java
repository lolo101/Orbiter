package orbiter.model;

import java.awt.Graphics;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public abstract class Body {

	protected final double[][] coords = new double[3][];

	public Body(double[] p, double[] v) {
		if (p.length != v.length) {
			throw new IllegalArgumentException("All coordinates must have the same dimension");
		}
		coords[0] = Arrays.copyOf(p, p.length);
		coords[1] = Arrays.copyOf(v, v.length);
		coords[2] = new double[p.length];
	}

	public final void applyDynamics(double dt) {
		int dimension = coords[0].length;
		for (int dim = 0; dim < dimension; ++dim) {
			coords[0][dim] += (coords[1][dim] * dt) + (coords[2][dim] * dt * dt / 2.0);
			coords[1][dim] += (coords[2][dim] * dt);
		}
	}

        /**
         * Calculate acceleration of this body.
         * The acceleration can be calculated using the given list of bodies.
         * <p>
         * Be aware that this body itself is in the list.
         * <p>
         * The bodies of the list MUST NOT be modified. Only this body's
         * acceleration may be mutated by this method.
         * <p>
         * Also be aware that bodies in the list may have inconsistent
         * accelerations, hence their acceleration should not be used to
         * calculate this body's acceleration.
         */
	protected abstract void interact(List<Body> others);

	protected abstract void paint(Graphics g);
}

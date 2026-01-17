package orbiter.boules;

import java.util.ArrayList;
import java.util.List;
import orbiter.Launcher;
import orbiter.model.Body;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class BoulesMain {

	static void main() {
		List<Body> bodies = new ArrayList<>();
		bodies.add(new Boule(
				new double[]{10.0, 5.0},
				new double[]{-3.0, 2.0},
				5.0));
		bodies.add(new Boule(
				new double[]{-13.0, -5.0},
				new double[]{.0, .0},
				5.0));
		bodies.add(new Boule(
				new double[]{100.0, -50.0},
				new double[]{1.0, 1.0},
				5.0));
		bodies.add(new Boule(
				new double[]{-10.0, 80.0},
				new double[]{-1.0, .0},
				5.0));
		bodies.add(new Boule(
				new double[]{-70.0, -50.0},
				new double[]{.0, -1.0},
				5.0));
		bodies.add(new Boule(
				new double[]{150.0, 100.0},
				new double[]{.0, .0},
				5.0));
		bodies.add(new Boule(
				new double[]{-200.0, -100.0},
				new double[]{.0, -5.0},
				5.0));
		Launcher.launch(bodies);
	}
}

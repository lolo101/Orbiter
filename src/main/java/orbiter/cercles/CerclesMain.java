package orbiter.cercles;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import orbiter.Launcher;
import orbiter.model.Body;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class CerclesMain {

	static void main() {
		Random rand = new Random();
		List<Body> bodies = new ArrayList<>();
		for (int i = 0; i < 100; ++i) {
			double x = 640.0 * rand.nextDouble() - 320.0;
			double y = 480.0 * rand.nextDouble() - 240.0;
			double v = 5.0 * rand.nextDouble();
			double a = 2.0 * Math.PI * rand.nextDouble();
			bodies.add(new Cercle(
					new double[]{x, y},
					new double[]{v * Math.cos(a), v * Math.sin(a)},
					5.0));
		}
		Launcher.launch(bodies);
	}
}

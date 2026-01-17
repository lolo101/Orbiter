package orbiter.gravity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import orbiter.Launcher;
import orbiter.model.Body;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Orbiter {

	static void main() {
		List<Body> bodies = new ArrayList<>();
		bodies.add(new Star(1000.0,
				new double[]{.0, .0},
//				new double[]{.5, .05},
				new double[]{.0, .05},
				Color.YELLOW,
				20.0f,
				3.0f));
//		bodies.add(new Star(100.0,
//				new double[]{.0, -50.0},
//				new double[]{-5.0, .0},
//				Color.RED,
//				10.0f,
//				2.0f));
		bodies.add(new Planet(10.0,
				new double[]{150.0, .0},
				new double[]{.0, -2.58},
				Color.BLUE,
				5.0f));
		bodies.add(new Planet(1.0,
				new double[]{160.0, .0},
				new double[]{.0, -3.7},
				Color.GRAY,
				3.0f));
		bodies.add(new Planet(10.0,
				new double[]{250.0, .0},
				new double[]{.0, -2.0},
				Color.PINK,
				5.0f));
		Launcher.launch(bodies);
	}
}

package orbiter;

import java.util.List;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import orbiter.model.Body;
import orbiter.model.OrbiterPanel;
import orbiter.model.Universe;

/**
 *
 * @author Loïc BROQUET lbroquet@online.fr
 */
public class Launcher {

	public static void launch(final List<Body> bodies) {
		final Universe univers = new Universe(bodies);
		SwingUtilities.invokeLater(() -> {
                    JFrame frame = new JFrame("Orbiter");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.add(new OrbiterPanel(univers, bodies));
                    frame.pack();
                    frame.setVisible(true);
                });
	}
}

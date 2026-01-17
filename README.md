# Orbiter

Orbiter is a Java-based simulation project that visualizes various physical models using Swing. It includes different types of simulations such as planetary gravity, bouncing balls, and other geometric interactions.

## Features

- **Gravity**: Simulates orbital mechanics with stars and planets.
- **Boules**: Visualizes balls attracted by farthest, repulsed by closest.
- **Cercles**: Multiple circles in a viscous fluid attracted with a 1/d force.
- **Turner**: Particles that exercise a force perpendicular to their distance.
 
![](./images/gravity.png)
![](./images/boules.png)
![](./images/cercles.png)

## Requirements

- **Java**: JDK 25 or higher (as specified in `pom.xml`).
- **Build Tool**: Apache Maven.

## Setup

1.  Clone the repository:
    ```bash
    git clone <repository-url>
    cd Orbiter
    ```

2.  Build the project:
    ```bash
    mvn clean package
    ```

## Running Simulations

The project contains multiple entry points for different simulations.

Press the RUN button to run/pause the simulation.

Start the simulations using Maven:

### Attracting/Repulsing Balls Simulation
```bash
mvn exec:java -Dexec.mainClass="orbiter.boules.BoulesMain"
```

### 2D-Gravity in viscous fluid Simulation
```bash
mvn exec:java -Dexec.mainClass="orbiter.cercles.CerclesMain"
```

### Gravity Simulation
```bash
mvn exec:java -Dexec.mainClass="orbiter.gravity.Orbiter"
```

### Turner Simulation
```bash
mvn exec:java -Dexec.mainClass="orbiter.turn.TurnerMain"
```

## Project Structure

```text
Orbiter/
├── pom.xml                 # Maven configuration
├── src/main/java/
│   └── orbiter/
│       ├── Launcher.java   # Common simulation launcher
│       ├── boules/         # Ball simulation
│       ├── cercles/        # Circle simulation
│       ├── gravity/        # Planetary gravity simulation
│       ├── model/          # Core simulation models and UI components
│       └── turn/           # Turner simulation
└── README.md
```

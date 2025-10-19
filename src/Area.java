import java.util.StringJoiner; // For better status formatting (optional, but improves robustness)

public class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // Lights 1-3, false = OFF

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        if (n > 0) {
            occupants += n;
            System.out.println(n + " occupants added to " + name + ". Total: " + occupants);
        } else {
            System.out.println("Error: Number must be positive.");
        }
    }

    public void removeOccupants(int n) {
        if (n > 0) {
            if (occupants >= n) {
                occupants -= n;
                System.out.println(n + " occupants removed from " + name + ". Total: " + occupants);
            } else {
                System.out.println("Error: Cannot remove more than current occupants (" + occupants + ").");
            }
        } else {
            System.out.println("Error: Number must be positive.");
        }
    }

    public void switchLightOn(int light) {
        if (light >= 1 && light <= 3) {
            lights[light - 1] = true;
            System.out.println("Light " + light + " turned ON in " + name);
        } else {
            System.out.println("Error: Light must be 1, 2, or 3.");
        }
    }

    public void switchLightOff(int light) {
        if (light >= 1 && light <= 3) {
            lights[light - 1] = false;
            System.out.println("Light " + light + " turned OFF in " + name);
        } else {
            System.out.println("Error: Light must be 1, 2, or 3.");
        }
    }

    public String getStatus() {
        StringJoiner lightStatus = new StringJoiner(", ");
        for (int i = 0; i < lights.length; i++) {
            lightStatus.add("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        return "Area: " + name + "\nOccupants: " + occupants + "\nLights: " + lightStatus;
    }
}

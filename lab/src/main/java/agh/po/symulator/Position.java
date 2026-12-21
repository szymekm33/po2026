package agh.po.symulator;

public class Position {
    double x;
    double y;

    public void updatePosition(double deltaX, double deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public String getPosition() {
        return "Current position is: (" + x + "," + y + ")";
    }

    public void move(double deltaT, double speed, Position target) {
        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 0 && speed > 0 && deltaT > 0) {
            double travelDistance = speed * deltaT;

            if (travelDistance >= distance) {
                x = target.getX();
                y = target.getY();
            } else {
                // Dividing by the distance gives a unit direction vector.
                double directionX = dx / distance;
                double directionY = dy / distance;

                updatePosition(travelDistance * directionX, travelDistance * directionY);
            }
        }
    }
    public boolean samePosition(Position target) {
        return Math.abs(x - target.getX()) < 0.000001
                && Math.abs(y - target.getY()) < 0.000001;
    }

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
}

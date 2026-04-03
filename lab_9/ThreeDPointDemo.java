class MyPoint {
    private double x;
    private double y;

    MyPoint() {
        this(0, 0);
    }

    MyPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double getX() {
        return x;
    }

    double getY() {
        return y;
    }

    double distance(MyPoint another) {
        return distance(another.getX(), another.getY());
    }

    double distance(double x, double y) {
        double dx = this.x - x;
        double dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

class ThreeDPoint extends MyPoint {
    private double z;

    ThreeDPoint() {
        this(0, 0, 0);
    }

    ThreeDPoint(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    double getZ() {
        return z;
    }

    @Override
    double distance(MyPoint another) {
        if (another instanceof ThreeDPoint) {
            ThreeDPoint threed = (ThreeDPoint) another;
            double dx = getX() - threed.getX();
            double dy = getY() - threed.getY();
            double dz = z - threed.getZ();
            return Math.sqrt(dx * dx + dy * dy + dz * dz);
        }
        return super.distance(another);
    }
}

class ThreeDPointDemo {
    public static void main(String[] args) {
        ThreeDPoint firstPoint = new ThreeDPoint();
        ThreeDPoint secondPoint = new ThreeDPoint(10, 30, 25.5);

        double distance = firstPoint.distance(secondPoint);
        System.out.println("Distance between (0,0,0) and (10,30,25.5) is " + distance);
    }
}

package math.geometry;

// LeetCode 1401 · Circle and Rectangle Overlapping
public class CircleAndRectangleOverlapping {
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {

        int closestX = Math.max(x1, Math.min(xCenter, x2));
        int closestY = Math.max(y1, Math.min(yCenter, y2));

        long dx = closestX - xCenter;
        long dy = closestY - yCenter;

        return dx * dx + dy * dy <= (long) radius * radius;
    }
}

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

record Point(int x, int y) {}

public class part2 {

    public static void main(String[] args) {

        Set<Point> points = new HashSet<>();
        
        try (BufferedReader reader = Files.newBufferedReader(Path.of(".txt"))) {
            String line;
            int row = 0;

            while ((line = reader.readLine()) != null) {

                for (int col = 0; col < line.length(); col++) {
                    if (line.charAt(col) == '#') {
                        points.add(new Point(row, col));
                    }
                }

                row++;
            }

        } catch (Exception e) {
            System.out.println("error: " + e.getMessage());
            return;
        }

        int sqrCounter = 0;

        for (Point p1 : points) {
            for (Point p2 : points) {

                if (p1.equals(p2)) continue;

                int dx = p2.x() - p1.x();
                int dy = p2.y() - p1.y();

                Point p3 = new Point(
                    p1.x() - dy,
                    p1.y() + dx
                );

                Point p4 = new Point(
                    p2.x() - dy,
                    p2.y() + dx
                );

                if (points.contains(p3) && points.contains(p4)) {
                    sqrCounter++;
                }
            }
        }

        System.out.println("Total squares: " + sqrCounter / 4);
    }
}
package tsp;

//======================================================================
public class TSP31 implements TSP {
    private record IndexedPoint (double x, double y, int index) {}
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        int closestPt = 0;
        IndexedPoint tmp;
        if (n-1 < 0) return;
        // Copy the array with indexes
        int length = t.length;
        IndexedPoint[] idxPts = new IndexedPoint[length];
        for (i = 0; i < length; i++) {
            idxPts[i] = new IndexedPoint(t[i].x, t[i].y, i);
        }
        // Ordering idxPts such as pts are ordered
        // Starting at n-1
        // Array being like [ordered , tail]
        tmp = idxPts[n-1];
        idxPts[n-1] = idxPts[0];
        idxPts[0] = tmp;
        path[0] = 0;
        for (i = 1; i < n; i++) {
            double shortestDistSqr = Double.MAX_VALUE;
            double ptX = idxPts[i - 1].x;
            double ptY = idxPts[i - 1].y;

            // Unrolled loop (2 at a time)
            for (j = i; j < n - 1; j += 2) {
                // First point
                double dx1 = ptX - idxPts[j].x;
                double dx1sqr = dx1 * dx1;
                if (dx1sqr < shortestDistSqr) {
                    double dy1 = ptY - idxPts[j].y;
                    double dist1 = dx1sqr + dy1 * dy1;
                    if (dist1 < shortestDistSqr) {
                        shortestDistSqr = dist1;
                        closestPt = j;
                    }
                }
                // Second point
                double dx2 = ptX - idxPts[j + 1].x;
                double dx2sqr = dx2 * dx2;
                if (dx2sqr < shortestDistSqr) {
                    double dy2 = ptY - idxPts[j + 1].y;
                    double dist2 = dx2sqr + dy2 * dy2;
                    if (dist2 < shortestDistSqr) {
                        shortestDistSqr = dist2;
                        closestPt = j + 1;
                    }
                }
            }

            // Tail case
            for (; j < n; j++) {
                double dx = ptX - idxPts[j].x;
                double dxsqr = dx * dx;

                if (dxsqr < shortestDistSqr) {
                    double dy = ptY - idxPts[j].y;
                    double dist = dxsqr + dy * dy;

                    if (dist < shortestDistSqr) {
                        shortestDistSqr = dist;
                        closestPt = j;
                    }
                }
            }

            tmp = idxPts[i];
            idxPts[i] = idxPts[closestPt];
            idxPts[closestPt] = tmp;
        }

        // Fill resulting path based on ordered idxPts
        for (i = 0; i < length; i++) {
            path[i] = idxPts[i].index;
        }
    }
}

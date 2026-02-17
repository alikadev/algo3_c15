package tsp;

//======================================================================
public class TSP28 implements TSP {
    private record IndexedPoint (double x, double y, int index) {}
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        int closestPt = 0;
        IndexedPoint tmp;
        if (n-1 < 0) return;
        // Copy the array with indexes
        IndexedPoint[] idxPts = new IndexedPoint[t.length];
        for (i = 0; i < idxPts.length; i++) {
            idxPts[i] = new IndexedPoint(t[i].x, t[i].y, i);
        }
        // Ordering idxPts such as pts are ordered
        // Starting at n-1
        // Array being like [ordered , tail]
        tmp = idxPts[n-1];
        idxPts[n-1] = idxPts[0];
        idxPts[0] = tmp;
        path[0] = 0;
        for(i=1; i<n; i++) {
            double shortestDistSqr = Double.MAX_VALUE;
            double ptX = idxPts[i-1].x;
            double ptY = idxPts[i-1].y;
            for(j=i; j<n; j++) {
                double dx = ptX - idxPts[j].x;
                double dy = ptY - idxPts[j].y;
                if (dx*dx < shortestDistSqr) {
                    double distanceSqr = dx * dx + dy * dy;
                    if (distanceSqr < shortestDistSqr) {
                        shortestDistSqr = distanceSqr;
                        closestPt = j;
                    }
                }
            }
            tmp = idxPts[i];
            idxPts[i] = idxPts[closestPt];
            idxPts[closestPt] = tmp;
        }
        // Fill resulting path based on ordered idxPts
        for (i = 0; i < idxPts.length; i++) {
            path[i] = idxPts[i].index;
        }
    }
}

package tsp;

//======================================================================
public class TSP27 implements TSP {
    private record IndexedPoint (TSPPoint pt, int index) {}
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        int closestPt = 0;
        IndexedPoint tmp;
        if (n-1 < 0) return;
        // Copy the array with indexes
        IndexedPoint[] idxPts = new IndexedPoint[t.length];
        for (i = 0; i < idxPts.length; i++)
            idxPts[i] = new IndexedPoint(t[i], i);
        // Ordering idxPts such as pts are ordered
        // Starting at n-1
        // Array being like [ordered , tail]
        tmp = idxPts[n-1];
        idxPts[n-1] = idxPts[0];
        idxPts[0] = tmp;
        path[0] = 0;
        for(i=1; i<n; i++) {
            double shortestDistSqr = Double.MAX_VALUE;
            TSPPoint pt = idxPts[i-1].pt;
            double ptX = pt.x;
            double ptY = pt.y;
            for(j=i; j<n; j++) {
                TSPPoint jPt = idxPts[j].pt;
                double dx = ptX - jPt.x;
                double dy = ptY - jPt.y;
                double distanceSqr = dx*dx + dy*dy;
                if (distanceSqr < shortestDistSqr) {
                    shortestDistSqr = distanceSqr;
                    closestPt = j;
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

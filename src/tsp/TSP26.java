package tsp;

import java.util.Arrays;

//======================================================================
public class TSP26 implements TSP {
    private record IndexedPoint (TSPPoint pt, int index) {}
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        int closestPt = 0;
        if (n-1 < 0) return;
        // Copy the array with indexes
        IndexedPoint[] idxPts = new IndexedPoint[t.length];
        for (i = 0; i < idxPts.length; i++)
            idxPts[i] = new IndexedPoint(t[i], i);
        // Ordering idxPts such as pts are ordered
        // Starting at n-1
        swap(idxPts, 0, n-1); // Starting = n - 1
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
            swap(idxPts, i, closestPt);
        }
        // Fill resulting path based on ordered idxPts
        for (i = 0; i < idxPts.length; i++) {
            path[i] = idxPts[i].index;
        }
    }

    private void swap(IndexedPoint[] t, int i, int j) {
        IndexedPoint p = t[i];
        t[i] = t[j];
        t[j] = p;
    }
}

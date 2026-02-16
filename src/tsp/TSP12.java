package tsp;
//======================================================================
public class TSP12 implements TSP {
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        boolean[] visited = new boolean[n];
        int thisPt, closestPt = 0;
        double shortestDistSqr;

        thisPt = n-1;
        if (thisPt < 0) return;
        visited[thisPt] = true;
        path[0] = n-1;  // chose the starting city
        for(i=1; i<n; i++) {
            shortestDistSqr = Double.MAX_VALUE;
            for(j=0; j<n; j++) {
                if (visited[j])
                    continue;
                double dx = t[thisPt].x - t[j].x;
                double dy = t[thisPt].y - t[j].y;
                double distanceSqr = dx*dx + dy*dy;
                if (distanceSqr < shortestDistSqr) {
                    shortestDistSqr = distanceSqr;
                    closestPt = j;
                }
            }
            path[i] = closestPt;
            visited[closestPt] = true;
            thisPt = closestPt;
        }
    }
}

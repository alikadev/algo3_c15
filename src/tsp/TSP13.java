package tsp;
//======================================================================
public class TSP13 implements TSP {
    public void salesman(TSPPoint[] t, int[] path) {
        int i, j;
        int n = t.length;
        int thisPt = n-1, closestPt = 0;
        if (thisPt < 0) return;
        boolean[] visited = new boolean[n];

        visited[thisPt] = true;
        path[0] = n-1;  // chose the starting city
        for(i=1; i<n; i++) {
            double shortestDistSqr = Double.MAX_VALUE;
            TSPPoint pt = t[thisPt];
            for(j=0; j<n; j++) {
                if (visited[j])
                    continue;
                double dx = pt.x - t[j].x;
                double dy = pt.y - t[j].y;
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

package tsp;
//======================================================================
public class TSP15 implements TSP {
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
            double ptX = pt.x;
            double ptY = pt.y;
            for(j=0; j<n; j++) {
                if (visited[j])
                    continue;
                TSPPoint jPt = t[j];
                double dx = ptX - jPt.x;
                double dy = ptY - jPt.y;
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

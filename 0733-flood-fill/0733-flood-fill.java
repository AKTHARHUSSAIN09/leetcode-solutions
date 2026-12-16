class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m=image.length;
        int n=image[0].length;
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        Queue<int[]> queue = new LinkedList<>();
        int original = image[sr][sc];
        if(original == color){
            return image;
        }
        queue.offer(new int[]{sr,sc});
        image[sr][sc]=color;
        while(!queue.isEmpty()){
            int curr[] = queue.poll();
            int r=curr[0];
            int c=curr[1];
            for(int d=0;d<4;d++){
                int nr=r+dr[d];
                int nc=c+dc[d];
                if(nr >= 0 && nr < m && nc >= 0 && nc < n && image[nr][nc]==original){
                    image[nr][nc]=color;
                    queue.offer(new int[]{nr,nc});
                }
            }
        }
        return image;
    }
}
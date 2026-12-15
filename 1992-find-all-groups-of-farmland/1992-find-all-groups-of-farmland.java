class Solution {
    public int[] func(int i,int j,int[][] land,boolean[][] vis){
        if(i==land.length || j==land[0].length || land[i][j]==0) return new int[]{0,0};
        vis[i][j]=true;
        int right=j,down=i;
        if(j+1<land[0].length && !vis[i][j+1]){
            int[] cur=func(i,j+1,land,vis);
            right=Math.max(right,cur[0]);down=Math.max(down,cur[1]);
        }
        if(i+1<land.length && !vis[i+1][j]){
            int[] cur=func(i+1,j,land,vis);
            right=Math.max(right,cur[0]);down=Math.max(down,cur[1]);
        }
        return new int[]{right,down};
    }
    public int[][] findFarmland(int[][] land) {
        int m=land.length,n=land[0].length;
        boolean[][] vis=new boolean[m][n];
        List<int[]> ans=new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1 && !vis[i][j]){
                    int[] req=new int[4];
                    req[0]=i;req[1]=j;
                    int[] res=func(i,j,land,vis);
                    req[2]=res[1];req[3]=res[0];
                    ans.add(req);
                }
            }
        }
        int[][] a =new int[ans.size()][4];
        
        for(int i=0;i<ans.size();i++){
            a[i]=ans.get(i);
        }
        return a;
    }
}
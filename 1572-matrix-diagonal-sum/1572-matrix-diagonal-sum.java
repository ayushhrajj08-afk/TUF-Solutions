class Solution {
    public int diagonalSum(int[][] mat) {
        if (mat.length==1){
            return mat[0][0];
        }
        else{
                int x=0;
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat[0].length;j++){
                    if(i==j){
                        x+=mat[i][j];
                    }
                }
            }
            int p=0;
            for(int a=0;a<mat.length;a++){
                for(int b=0;b<mat[0].length;b++){
                    if(a+b==mat.length-1){
                        p+=mat[a][b];
                    }
                }
            }
            if(mat.length%2!=0){
                int z=mat.length/2;
                return x+p-mat[z][z];
            }
            else{
                return x+p;   
            }

        }
    }
}
package org.example.Recursion.Hard;

public class WordSearch {
    public static void main(String[] args) {
       Character board[][] = { {'A', 'B', 'C', 'E'} , {'S' ,'F' ,'C' ,'S'} , {'A', 'D', 'E', 'E'} };
       int n = board.length;
       int m = board[0].length;
       boolean visited[][] = new boolean[n][m];

       String word = "ABCCED";

       for(int i = 0 ; i < board.length ; i++){
           for(int j = 0 ; j < board[0].length ; j++){
               if(board[i][j] == word.charAt(0) && optimal(board , word , 0 , i , j , visited)){
                   System.out.println("found...");
                   return;
               }
           }
       }

        System.out.println("not found...");
    }

    public static boolean optimal(Character arr[][] , String word , int ind , int row , int col , boolean visited[][]){
        if(word.length() <= ind){
            return true;
        }

         if(row < 0 || row >= arr.length || col < 0 || col >= arr[0].length){
             return false;
         }

         if(arr[row][col] != word.charAt(ind)){
             return false;
         }

        if(visited[row][col]){
            return false;
        }

         visited[row][col] = true;
         int dr[] = {-1 , 1 , 0 , 0};
         int dc[] = {0 , 0 , -1 , 1};
         for(int i = 0 ; i < 4 ; i++){
             int nr = row + dr[i];
             int nc = col + dc[i];

             if(optimal(arr , word , ind + 1 , nr , nc , visited)){
                 visited[row][col] = false;
                 return true;
             }
         }

        visited[row][col] = false;
        return false;
    }
}

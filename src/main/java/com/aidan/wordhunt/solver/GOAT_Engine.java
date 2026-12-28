package com.aidan.wordhunt.solver;

import java.util.HashSet;

public class GOAT_Engine
{
    private static final int[][] DIRECTIONS =
            {
                    {-1,-1}, {-1,0}, {-1,1},{0,-1}, {0,1},{1,-1}, {1,0}, {1,1}
            };
    public void dfs(
            int row,
            int col,
            boolean[][] visited,
            StringBuilder current,
            Trie trie,
            char[][] grid,
            HashSet<String> results
    )
    {
        visited[row][col] = true;
        current.append(grid[row][col]);

        if (!trie.containsPrefix(current.toString())) //prunes path due to that direction not containing prefix unmarks the visited char
        {
            current.deleteCharAt(current.length()-1);
            visited[row][col] = false;
            return;
        }
        if(trie.containsWord(current.toString())) //checks for single letter words
            results.add(current.toString());

        for (int[] dir : DIRECTIONS)
        {
            int newRow = row + dir[0];
            int newCol = col + dir[1];

            if (isValid(newRow,newCol, grid.length) && !visited[newRow][newCol])
            {
                dfs(newRow, newCol, visited, current,trie,grid,results);
            }
        }

        current.deleteCharAt(current.length() -1 );
        visited[row][col] = false;

    }
    public HashSet<String> findWords(char[][] grid, Trie trie)
    {
        int n = grid.length;
        HashSet<String> results = new HashSet<>();
        boolean[][] visited = new boolean[n][n];
        StringBuilder current = new StringBuilder();

        for (int i = 0; i <n ; i++)
        {
            for (int j = 0; j <n ; j++)
            {
                dfs(i,j,visited,current,trie,grid,results);
            }
        }
        return results;
    }



    private boolean isValid(int r, int c, int n)
    {
        return r>= 0 && r < n && c>=0 && c < n;
    }
}

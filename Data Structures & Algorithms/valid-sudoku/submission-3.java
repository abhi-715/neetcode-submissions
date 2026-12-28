class Solution {
    public boolean isValidSudoku(char[][] board) {
        int N = 9;
        // Create Array of HashSets of Character
        HashSet<Character>[] rows = new HashSet[N];
        HashSet<Character>[] cols = new HashSet[N];
        HashSet<Character>[] boxes = new HashSet[N];
        // Initialize all indices of Array with HashSet<Charachter>
        for(int i= 0; i<N; i++){
            rows[i] = new HashSet<Character>();
            cols[i] = new HashSet<Character>();
            boxes[i] = new HashSet<Character>();
        }

        for(int i = 0; i< N; i++){
            for(int j = 0; j < N; j++){
                char val = board[i][j];

                if(val == '.'){
                    continue;
                }
                // Identify BoxIndex
                int boxIdx = (i/3)*3+(j/3); 
                if(!rows[i].add(val) || !cols[j].add(val) || !boxes[boxIdx].add(val))       return false;
            }
        }
        return true;

    }
}

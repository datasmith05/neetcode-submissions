class Solution {
    public boolean isValidSudoku(char[][] board) {
        //Create the list of set for storing the numbers of each row, column and square
        //Can also use the Set<Integer>[] for Set of array
        List<Set<Integer>> rows = new ArrayList<>();
        List<Set<Integer>> cols = new ArrayList<>();
        List<Set<Integer>> squares = new ArrayList<>();

        //Initialize the each set of list for storing
        for(int i = 0; i < 9; i++){
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            squares.add(new HashSet<>());
        }

        //Iterate through every element for checking if it is present or not in the set 
        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                
                //Skip the iteration if it is empty
                if(board[i][j] == '.'){
                    continue;
                }
                
                //Convert the char into integer 
                //Can also use "char value = board[i][j]" for checking
                int num = board[i][j] - '0';

                //Check if number is already exists and return false if it is. 
                if(rows.get(i).contains(num) || cols.get(j).contains(num) || squares.get((i/3) * 3 + (j/3)).contains(num)){
                    return false;
                }

                //If not exist add it to the set
                rows.get(i).add(num);
                cols.get(j).add(num);
                squares.get((i/3) * 3 + (j/3)).add(num);

            }
        }

        return true;
    }
}

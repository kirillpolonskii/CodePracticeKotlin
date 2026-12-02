package top_interview_150.graph_general.medium

class Solution {
    var m = 1
    var n = 1
    fun solve(board: Array<CharArray>): Unit {
        // пройтись по краям и, при встрече 0, от него пойти по всему региону и заменить на r
        m = board.size // кол-во строк
        n = board[0].size // кол-во столбцов
        for (i in 0..<n){
            if (board[0][i] == 'O'){
                recursiveRegionColoring(board, 0, i)
            }
        }
        for (i in 0..<m){
            if (board[i][n-1] == 'O'){
                recursiveRegionColoring(board, i, n-1)
            }
        }
        for (i in n-1 downTo 0){
            if (board[m-1][i] == 'O'){
                recursiveRegionColoring(board, m-1, i)
            }
        }
        for (i in m-1 downTo 0){
            if (board[i][0] == 'O'){
                recursiveRegionColoring(board, i, 0)
            }
        }
        // заменить r обратно на о, а оставшиеся о на х
        for (i in 0..<m){
            for (j in 0..<n){
                if (board[i][j] == 'R'){
                    board[i][j] = 'O'
                }
                else if (board[i][j] == 'O'){
                    board[i][j] = 'X'
                }
            }
        }
    }
    fun recursiveRegionColoring(board: Array<CharArray>,
                                curRow: Int, curCol: Int){
        board[curRow][curCol] = 'R'
        if (curRow - 1 > -1 && board[curRow - 1][curCol] == 'O'){
            recursiveRegionColoring(board, curRow - 1, curCol)
        }
        if (curCol - 1 > -1 && board[curRow][curCol - 1] == 'O'){
            recursiveRegionColoring(board, curRow, curCol - 1)
        }
        if (curCol + 1 < n && board[curRow][curCol + 1] == 'O'){
            recursiveRegionColoring(board, curRow, curCol + 1)
        }
        if (curRow + 1 < m && board[curRow + 1][curCol] == 'O'){
            recursiveRegionColoring(board, curRow + 1, curCol)
        }
    }

}
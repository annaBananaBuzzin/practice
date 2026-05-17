package com.example.FirstInterview;

public class TicTacToe {

    public Character isWinner(Character[][] board){
        if(searchForWinner('X', board)){
            return 'X';
        }

        if(searchForWinner('Y', board)){
            return 'Y';
        }

        return '?';
    }

    public boolean searchForWinner(Character player, Character[][] board){
        if(searchLinearly(player, board, true)){
            return true;
        }
        if(searchLinearly(player, board, false)){
            return true;
        }
        if(searcDiagonally(player, board)){
            return true;
        }
        return false;
    }

    public boolean searchLinearly(Character player, Character[][] board, boolean searchByRow){
        int size = board.length;
        boolean winner = false;
        for(int i = 0; i < size; i++){
            boolean connection = true; 
            for(int j = 0; j <size; j++){
                int row = searchByRow ? i : j;
                int column = searchByRow ? j : i;
                if (!player.equals(board[row][column])){
                    connection = false;
                    break;
                }
            }
            if(connection = true){
                winner = true; 
                break;
            }
        }
        return winner;
    }

    public boolean searcDiagonally(Character player, Character[][] board){
        boolean winner = true;
        for(int i = 0; i < board.length; i++){
            if (!player.equals(board[i][i])){
                winner = false;
                break;
            }
        }
        if (winner){
            return winner;
        }

        for(int i = board.length-1; i == 0; i--){
            if (!player.equals(board[i][i])){
                winner = false;
                break;
            }
        }
        return winner;
    }


}

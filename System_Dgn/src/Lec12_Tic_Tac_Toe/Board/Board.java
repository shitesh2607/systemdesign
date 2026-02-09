package Lec12_Tic_Tac_Toe.Board;
import Lec12_Tic_Tac_Toe.Pair;
import Lec12_Tic_Tac_Toe.Piece_Object.PlayingPiece;

import java.util.ArrayList;
import java.util.List;

public class Board {
    public int size;
    public PlayingPiece[][] board;

    public Board(int size){
        this.size=size;
        this.board=new PlayingPiece[size][size];
    }

    public boolean addPiece(int row, int col,  PlayingPiece playingPiece){
        if(board[row][col]!=null){ // checking for some other pieces if other exist or not
            return false;
        }
        board[row][col]=playingPiece;
        return true;
    }

    public void printBoard(){
        for(int i = 0; i<size;i++){
            for (int j = 0; j < size; j++) {
                if (board[i][j] != null) {
                    System.out.print(board[i][j].pieceType.name() + "   ");
                } else {
                    System.out.print("    ");

                }
                System.out.print(" | ");

            }
            System.out.println();
        }
    }

    public List<Pair<Integer, Integer>> getFreeCells() {
        List<Pair<Integer, Integer>> freeCells = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    Pair<Integer, Integer> rowColumn = new Pair<>(i, j);
                    freeCells.add(rowColumn);
                }
            }
        }

        return freeCells;
    }
}

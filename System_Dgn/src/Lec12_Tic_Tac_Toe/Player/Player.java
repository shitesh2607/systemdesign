package Lec12_Tic_Tac_Toe.Player;

import Lec12_Tic_Tac_Toe.Piece_Object.PlayingPiece;

public class Player {
    public String PlayerName;
    public PlayingPiece piece;

    public Player(String name, PlayingPiece playingPiece){
        this.PlayerName=name;
        this.piece=playingPiece;
    }

    public String getPlayerName() {
        return PlayerName;
    }

    public void setPlayerName(String playerName) {
        PlayerName = playerName;
    }

    public void setPiece(PlayingPiece piece) {
        this.piece = piece;
    }

    public PlayingPiece getPiece() {
        return piece;
    }
}

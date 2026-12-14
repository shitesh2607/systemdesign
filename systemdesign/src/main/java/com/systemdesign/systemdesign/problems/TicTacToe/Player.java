package com.systemdesign.systemdesign.problems.TicTacToe;

public class Player {

    public String name;
    public PlayingPiece piece;


    public Player(String name, PlayingPiece piece){
        this.name=name;
        this.piece=piece;
    }

    public void setName(String n){
        this.name=n;
    }
    public void setPiece(PlayingPiece p){
        this.piece=p;
    }

    public String getName(){
        return name;
    }
    public PlayingPiece getPiece(){
        return piece;
    }
}

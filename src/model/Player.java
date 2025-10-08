package model;
public class Player {
    String name;
    boolean win;
    Symbol symbol; 

    public Player (String name, Symbol symbol){
        this.name = name;
        this.symbol = symbol;
    }

    public void setWin(boolean win){
        this.win = win;
    }

    public String getName(){
        return name;
    }

    public Symbol getSymbol(){
        return symbol;
    }
}

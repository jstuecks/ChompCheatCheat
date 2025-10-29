public class Board {
    private int[] columns;

    private int moveX;
    private int moveY;

    public Board(int column1, int column2, int column3){
        columns = new int[3];
        columns[0] = column1;
        columns[1] = column2;
        columns[2] = column3;

    }
    public void printBoard(){
        System.out.print(columns[0] + " "+ columns[1] + " " + columns[2]);
    }

    public int[] getColumns(){
        return columns;
    }
    public void setMoveX(int X){
        moveX = X;
    }
    public void setMoveY(int Y){
       moveY = Y;
    }
    public int getMoveX(){
        return moveX;
    }
    public int getMoveY() {
        return moveY;
    }




    //move x and move y //not sure how I would go about doing this

}

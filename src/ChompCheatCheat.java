//Chomp Version 2.0

//Complete rewrite to change the board to a 2 dimensional array
//Kendall Chun 3/21/2021

//*******************************************************************************
// Class Definition Section

public class ChompCheatCheat {


    private Board[] allBoards;
    private Board[] allReductions;
    private Board[] losingBoards;
    private Board[] winningBoards;

    int boardNumber = 0; //i think this works as like a counter almost, at the end of the loop ill do boardNumber++ so it goes to 1, then 2, and so on. I think this would make it so it fills a different array, 0-18 or 19 total.
    int reductionNumber = 0; // same thing that i did for board number earlier, works as counter

    private int numberOfLosingBoards;
    private int numberOfWinningBoards;

    boolean isAWinner = false;
    boolean isALoser = false;



    // Main method definition
    // This is the code that runs first and automatically
    public static void main(String[] args) {
        ChompCheatCheat myGame = new ChompCheatCheat();   //creates a new instance of the game
    }

    // Constructor Method
    // This has the same name as the class
    // This section is the setup portion of the program
    // Initialize your variables and construct your program objects here.
    public ChompCheatCheat() {

        allReductions = new Board[1000];
        allBoards = new Board[19];

        losingBoards = new Board[1000];
        losingBoards[0] = new Board(1, 0, 0); // hardcodes first losing board
        numberOfLosingBoards = 1;

        winningBoards = new Board[1000];
        numberOfWinningBoards = 0;
        printBoards();

    }

//0: DETERMINE ALL BOARDS YOU WANT TO SOLVE

    //i think if i change this to array, which i called at the top, I should be able to then use the loop to store the boards later, as winning or losing, because rn it just prints them and doesn't actually store them
    public void printBoards() {
        for (int column1 = 1; column1 <= 3; column1++) {
            for (int column2 = 0; column2 <= 3; column2++) {
                for (int column3 = 0; column3 <= 3; column3++) {
                    if (column1 >= column2 && column2 >= column3) {
                        allBoards[boardNumber] = new Board(column1, column2, column3);
                        int[] columns = allBoards[boardNumber].getColumns();

                        allBoards[boardNumber].printBoard();
                        reductions(column1, column2, column3);
                        checkLosingBoards();
                        if (reductionNumber >= 1) {
                            reductionNumber--;
                        }


                        boolean hasAWinningMove = false;
                        //figure this out tmw - only works if last board is a losing board

                        //maybe use different loop to fix it
                        for (int x = 0; x <= reductionNumber; x++) {
                            int[] columnsReduced = allReductions[x].getColumns();

                            for(int y = 0; y <= numberOfLosingBoards-1; y++){
                                int[] losingColumns = losingBoards[y].getColumns();
                                if (columnsReduced[0] == losingColumns[0] && columnsReduced[1] == losingColumns[1] && columnsReduced[2] == losingColumns[2]) {
                               hasAWinningMove = true;
                           }
                        }
                        if (hasAWinningMove == true) {
                            System.out.print(" -> Click (" + allReductions[x].getMoveX() + "," + allReductions[x].getMoveY() + ") ");
                            break; //so that it finds first winner and then stops
                            }
                        }
                        if(hasAWinningMove == false){
                            System.out.print(" -> Click (" + allReductions[reductionNumber].getMoveX()+ "," + allReductions[reductionNumber].getMoveY() + ")");
                       }
                        System.out.println();
                            boardNumber++;
                    }
                }
            }
    }
        System.out.println();
        System.out.println("NOTE: For all losing boards, there is no winning move. Therefore, the suggested move makes the smallest possible move to hopefully delay a loss.");
    }


    //1: FOR EACH BOARD, LIST OUT ALL POSSIBLE NEXT MOVES (FIRST MOVE)
    public void reductions(int column1, int column2, int column3) {
        //column 1 moves
        reductionNumber = 0;
        allReductions[reductionNumber]= new Board(0,0,0);

        for (int x = 1; x < column1; x++) {
            int newC1 = x;
            int newC2 = column2;
            int newC3 = column3;

            if (newC2 > newC1) {
                newC2 = newC1;
            }
            if (newC3 > newC2) {
                newC3 = newC2;
            }

            allReductions[reductionNumber] = new Board(newC1, newC2, newC3);
            int[] columns = allReductions[reductionNumber].getColumns();

            if (reductionNumber == 0) { //this is all for looks, so that after the initial board, it prints a colon, then after each reduction, it prints a comma
                System.out.print(": ");
            } else {
                System.out.print(", ");
            }
//            System.out.print("move: (0," + (x) + ") ");

            allReductions[reductionNumber].setMoveX(0);
            allReductions[reductionNumber].setMoveY(x);

            allReductions[reductionNumber].printBoard();
            reductionNumber++;

        }
        //column 2 moves
        for (int x = 0; x < column2; x++) {
            int newC1 = column1;
            int newC2 = x;
            int newC3 = column3;

            if (newC2 > newC1) {
                newC2 = newC1;
            }
            if (newC3 > newC2) {
                newC3 = newC2;
            }
            allReductions[reductionNumber] = new Board(newC1, newC2, newC3);


            if (reductionNumber == 0) { //this is all for looks, so that after the initial board, it prints a colon, then after each reduction, it prints a comma
                System.out.print(": ");
            } else {
                System.out.print(", ");
            }
//            System.out.print("move: (1," + (x) + ") ");

            allReductions[reductionNumber].setMoveX(1);
            allReductions[reductionNumber].setMoveY(x);

            allReductions[reductionNumber].printBoard();
            reductionNumber++;

        }
        //column 3 moves
        for (int x = 0; x < column3; x++) {
            int newC1 = column1;
            int newC2 = column2;
            int newC3 = x;

            if (newC2 > newC1) {
                newC2 = newC1;
            }
            if (newC3 > newC2) {
                newC3 = newC2;
            }
            allReductions[reductionNumber] = new Board(newC1, newC2, newC3);

            if (reductionNumber == 0) { //this is all for looks, so that after the initial board, it prints a colon, then after each reduction, it prints a comma
                System.out.print(": ");
            } else {
                System.out.print(", ");
            }
//            System.out.print("move: (2," + (x) + ") ");

            allReductions[reductionNumber].setMoveX(2);
            allReductions[reductionNumber].setMoveY(x);
            allReductions[reductionNumber].printBoard();
            reductionNumber++;
        }
    }

    public void checkLosingBoards() {
        boolean isAWinner = false;
        boolean isALoser = false;

        if (reductionNumber == 0) { //Im not sure if I did this right, I was gonna use a try and catch exception but couldn't figure it out. this is in place of it because it keeps giving me nullpointer exception when it tries to run this method. It does this because for the very first board, there are no reductions, yet the checklosingbaords nethod is using the reductions to determine winning or losing board. so this right here only looks at the orginal boards
            int[] columnsOriginal = allBoards[boardNumber].getColumns();
            for (int y = 0; y < numberOfLosingBoards; y++) { // loop to check if the current reduction is a losing board
                int[] losingColumns = losingBoards[y].getColumns();
                if (columnsOriginal[0] == losingColumns[0] && columnsOriginal[1] == losingColumns[1] && columnsOriginal[2] == losingColumns[2]) {
                    isALoser = true;
                }
            }

        } else {

            for (int x = reductionNumber - 1; x >= 0; x--) {
                int[] columnsReduced = allReductions[x].getColumns();
                for (int y = 0; y < numberOfLosingBoards; y++) {
                    int[] losingColumns = losingBoards[y].getColumns();
                    if (columnsReduced[0] == losingColumns[0] && columnsReduced[1] == losingColumns[1] && columnsReduced[2] == losingColumns[2]) {
                        isAWinner = true;
                        winningBoards[numberOfWinningBoards] = allBoards[boardNumber];
                        numberOfWinningBoards++;
                    }
                }
            }
        }

        boolean allMovesLeadToWinningBoard = true; //use this boolean to assume that its true unless there is a move that isn't a winning board

        for (int x = 0; x < reductionNumber; x++) {
            int[] columnsReduced = allReductions[x].getColumns();
            boolean currentReductionIsAWinner = false;

            for (int y = 0; y < numberOfWinningBoards; y++) {
                int[] winningColumns = winningBoards[y].getColumns();
                if (columnsReduced[0] == winningColumns[0] && columnsReduced[1] == winningColumns[1] && columnsReduced[2] == winningColumns[2]) {
                    currentReductionIsAWinner = true;
                }
            }
            if (currentReductionIsAWinner == false) {
                allMovesLeadToWinningBoard = false;
            }
        }
        if (allMovesLeadToWinningBoard == true) {
            isALoser = true;
            losingBoards[numberOfLosingBoards] = allBoards[boardNumber];
            numberOfLosingBoards++;

        }


        // this is the process for checking losing boards but it only works rn with the hardcoded losing board
        // next step is to have smth within this method that works almost to learn each losing and winning board
        // essentially working up from the 1 by 1 board, it can get to all boards just by knowing that 1 0 0 is a losing board

        if (isAWinner == true) {
            System.out.print(" -> WIN");
        } else if (isALoser == true) {
            System.out.print(" -> LOSE");
        } else {
            System.out.print(" -> IDK");
        }
    }
}




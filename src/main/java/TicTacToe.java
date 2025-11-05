import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board [][] = new String[ROWS][COLS];
    private static int gameNumber = 1;
    private static int Xwins = 0;
    private static int Owins = 0;



    private static void clearBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = " ";
            }
        }
    }
    private static void display(){
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print("["+board[i][j]+"]");
            }
            System.out.println();
        }
    }
    private static boolean isValidMove(int row, int col){
        return board[row][col].equals(" ");
    }
    private static boolean isWin(String player){
        return isColWin(player) || isRowWin(player) || isDiagonalWin(player);
    }
    private static boolean isColWin(String player){
        for (int i = 0; i < COLS; i++) {
            if(board[0][i].equals(player) && board[1][i].equals(player) && board[2][i].equals(player)){
                return true;
            }
        }
        return false;
    }
    private static boolean isRowWin(String player){
        for (int i = 0; i < ROWS; i++) {
            if(board[i][0].equals(player) && board[i][1].equals(player) && board[i][2].equals(player)){
                return true;
            }
        }
        return false;
    }
    private static boolean isDiagonalWin(String player) {
        // Top-left to bottom-right
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        }
        // Top-right to bottom-left
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) {
            return true;
        }
        return false;
    }
    private static boolean isTie() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j].equals(" ")) {
                    return false;
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String currentPlayer;


        System.out.println("Welcome To Tic Tac Toe");


        do{ // Play Loop
            currentPlayer = "X";
            int moveCount = 0;
            boolean playing = true;


            clearBoard();

            System.out.println("\nGame number: " + gameNumber);
            System.out.println("X wins: " + Xwins + " | O wins: " +Owins);

            do{ // individual Game Loop
                int colMove;
                int rowMove;


                display();
                do {
                    System.out.println("Player " + currentPlayer + "'s turn: ");
                    colMove = SafeInput.getRangedInt(in, "Enter the column you would like to place", 1, 3) - 1;
                    rowMove = SafeInput.getRangedInt(in, "Enter the row you would like to place", 1, 3) - 1;
                    if(!isValidMove(rowMove, colMove)){
                        System.out.println("Invalid move");
                    }
                }while (!isValidMove(rowMove, colMove));
                board[rowMove][colMove] = currentPlayer;

                moveCount++;

                if(moveCount >= 5 && isWin(currentPlayer)){
                    System.out.println();
                    System.out.println("Congratulations! Player " + currentPlayer + " wins!");
                    if(currentPlayer.equals("X")){
                        Xwins ++;
                    }
                    if(currentPlayer.equals("O")){
                        Owins ++;
                    }
                    display();
                    playing = false;
                } else if (isTie()) {
                    System.out.println();
                    System.out.println("This Round is a tie");
                    display();
                    playing = false;
                } else {
                    //Continue Game

                    //Switch Player
                    if(currentPlayer.equals("X")){
                        currentPlayer = "O";
                    } else {
                        currentPlayer = "X";
                    }
                }
            }while (playing);
            gameNumber++;
        } while (SafeInput.YNConfirm(in, "Would you like to play again?"));

    }
}

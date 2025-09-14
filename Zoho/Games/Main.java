import java.util.*;

public class Main {
    public static void main(String[] args) {
        SNAKEGAME snakeGame = new SNAKEGAME(6, 6);
        snakeGame.start();
    }
}

class Node {
    int row, col;
    Node(int r, int c) {
        this.row = r;
        this.col = c;
    }
}

class SNAKEGAME {
    private final char[][] board;
    private final Queue<Node> snakeBody = new LinkedList<>();
    private final Random random = new Random();
    private int row = 0;
    private int col = 0;
    private char head = '>';
    private int foodRow, foodCol;

    public SNAKEGAME(int row, int col) {
        board = new char[row][col];
        snakeBody.add(new Node(0, 0));
        board[0][0] = head;
        generateFood();
    }

    public void start() {
        Scanner in = new Scanner(System.in);
        printBoard();

        while (true) {
            System.out.println("Enter move (U,L,D,R): ");
            char move = in.next().toUpperCase().charAt(0);

            if (makeMove(move)) {
                printBoard();
            } else {
                System.out.println("💀 Game over!");
                break;
            }
        }
        in.close();
    }

    private boolean makeMove(char direction) {
        int newRow = row;
        int newCol = col;
        char newHead = head;

        switch (direction) {
            case 'U':
                newRow--;
                newHead = '^';
                break;
            case 'D':
                newRow++;
                newHead = 'v';
                break;
            case 'L':
                newCol--;
                newHead = '<';
                break;
            case 'R':
                newCol++;
                newHead = '>';
                break;
            default:
                System.out.println(" Invalid move");
                return true;
        }

        // Check wall or snake collision
        if (!isValidMove(newRow, newCol)) {
            return false;
        }

        // Check food
        if (newRow == foodRow && newCol == foodCol) {
            snakeBody.add(new Node(newRow, newCol));
            row = newRow;
            col = newCol;
            head = newHead;
            board[row][col] = head;
            generateFood();
        } else {
            // Move normally
            Node tail = snakeBody.poll();
            board[tail.row][tail.col] = '\0';

            snakeBody.add(new Node(newRow, newCol));
            row = newRow;
            col = newCol;
            head = newHead;
            board[row][col] = head;
        }

        return true;
    }

    private boolean isValidMove(int r, int c) {
        return r >= 0 && r < board.length && c >= 0 && c < board[0].length;
    }

    private void generateFood() {
        while (true) {
            int r = random.nextInt(board.length);
            int c = random.nextInt(board[0].length);
            if (board[r][c] == '\0') {
                foodRow = r;
                foodCol = c;
                board[r][c] = 'X';
                break;
            }
        }
    }

    private void printBoard() {
        System.out.println();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c] == '\0') {
                    System.out.print(". ");
                } else {
                    System.out.print(board[r][c] + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}

package lenawoah;

import java.util.Arrays;

public class Space {
    public static int[] space(String input, int x, int y){
        char[][] board = new char[5][8];


        for (char[] value : board) {
            Arrays.fill(value, '-');
        }
        switch (input) {
            case "s" -> {
                board[y][x] = '-';
                y++;
                if(y >= 4){
                    y = 4;
                }
                board[y][x] = 'X';
                break;
            }
            case "w" -> {
                board[y][x] = '-';
                y--;
                if(y <= 0){
                    y = 0;
                }
                board[y][x] = 'X';
                break;
            }
            case "a" -> {
                board[y][x] = '-';
                x--;
                if(x <= 0){
                    x = 0;
                }
                board[y][x] = 'X';
                break;
            }
            case "d" -> {
                board[y][x] = '-';
                x++;
                if(x >= 4){
                    x = 4;
                }
                board[y][x] = 'X';
                break;
            }
            default -> board[x][y] = 'X';
        }
        for (char[] chars : board) {
            for (char aChar : chars) {
                System.out.print(aChar + " ");
            }
            System.out.println();
        }
        return new int[]{x,y};}
}


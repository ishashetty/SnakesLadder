package org.SnakesLadder;

import java.util.Map;

public class GameBoard {
    private final int numCells;

    private final static int DEFAULT_BOARD_SIZE = 100;
    private final Map<Integer, CategoryEntity> positionWiseCategory;
    public GameBoard(int numCells, Map<Integer, CategoryEntity> positionWiseCategory) {
        this.numCells = numCells;
        this.positionWiseCategory = positionWiseCategory;
    }

    public GameBoard(Map<Integer, CategoryEntity> positionWiseCategory) {
        this(DEFAULT_BOARD_SIZE, positionWiseCategory);
    }

    public int getNumCells () {
        return this.numCells;
    }

    public Map<Integer, CategoryEntity> getPositionWiseCategory () {
        return this.positionWiseCategory;
    }

//    cols = 4 rows = 3

    private void printBoard () {
        int rows = -1, maxSplit = this.numCells / 2, minDiff = Integer.MAX_VALUE, cols = maxSplit;
        int minRows = 2, minCols = 2;

        while (cols >= 2) {
            rows = this.numCells / cols;
            int diff = Math.abs(rows - cols);
            if (diff <= minDiff) {
                minDiff = diff;
                minRows = rows;
                minCols = cols;
            }
            cols --;
        }
        int cellNum = 1;
        int board[][] = new int[rows][rows];

        for (Map.Entry<Integer, CategoryEntity> entry : positionWiseCategory.entrySet()) {
            CategoryEntity cell = entry.getValue();
        }

        for (int r = 1; r <= rows; r ++) {
            for (int c = 1; c <= cols; c++) {
                if (positionWiseCategory.containsKey(cellNum)) {
                    CategoryEntity cell = positionWiseCategory.get(cellNum);
                    int cateCode = 0;
                    if (cell.getCategory().equals(Category.LADDER)) {
                        cateCode = -1;
                    }
                    else {
                        cateCode = -3;
                    }
                    board[r][c] = cateCode;
//                    board[]
                }
                else {
                    board[r][c] = cellNum;
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}

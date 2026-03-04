/*
 * Copyright (c) 2026 Sakire Arslan Ay
 *
 * This file was developed for educational purposes as part of CS4233:
 * Object-Oriented Analysis & Design at Worcester Polytechnic Institute.
 *
 * All rights reserved. Redistribution and modification outside the scope
 * of this course are not permitted without prior written permission.
 */
package spreadsheet.Model;

import java.util.Objects;

/*
 * Represents the coordinates of a cell in the spreadsheet.
 * Consists of a row and a column.
 */
public class CellCoord {
    private final int row;
    private final int col;

    public CellCoord(int row, int col) {
        this.row = row;
        this.col = col;
    }
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /**
     * Constructs a cell coordinate from a string. For example, "B3" is in column 2 and
     * row 3
     */
    public static CellCoord fromString(String s) {
        int row = parseRow(s);
        int col = parseCol(s);
        return new CellCoord(row, col);
    }

    /* Override equals and hashCode for proper functioning in hash-based collections */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CellCoord that = (CellCoord) obj;
        return row == that.row && col == that.col;
    }

    /* Override hashCode for proper functioning in hash-based collections */
    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    /**
     * Returns the columm number corresponding to {@code ref}, where A=0, B=1, ...,
     * AA=26, ...
     */
    private static int parseCol(String ref) {
        int col = 0;
        int i = 0;
        while (i < ref.length() && Character.isLetter(ref.charAt(i))) {
            col = col * 26 + (Character.toUpperCase(ref.charAt(i)) - 'A');
            i++;
        }
        return col;
    }

    /**
     * Returns the row number corresponding to {@code ref}.
     */
    private static int parseRow(String ref) {
        int i = 0;
        while (i < ref.length() && Character.isLetter(ref.charAt(i))) {
            i++;
        }
        return Integer.parseInt(ref.substring(i)) - 1;
    }

    @Override
    public String toString() {
        // Convert column number to letters
        int c = col;
        StringBuilder colStr = new StringBuilder();
        do {
            colStr.insert(0, (char) ('A' + (c % 26)));
            c = c / 26 - 1;
        } while (c >= 0);
        // Convert row number to 1-based
        return colStr.toString() + (row + 1);
    }
}

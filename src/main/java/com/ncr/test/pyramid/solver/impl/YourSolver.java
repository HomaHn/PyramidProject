package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: This is your 3rd task.
 * Please implement the class to satisfy the interface. *
 */

/**
 * This solver uses a bottom-up dynamic programming approach
 * to find the maximum path sum in a pyramid.
 */
public class YourSolver implements PyramidSolver {

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        final int rows = pyramid.getRows();

        // Copy the top row into 'prev' as the initial DP state
        long[] prev = new long[rows];
        for (int c = 0; c < rows; c++) {
            prev[c] = pyramid.get(0, c);
        }

        // Build the DP solution row by row
        // Each row has one fewer element than the row above it
        for (int r = 1; r < rows; r++) {
            final int len = prev.length - 1;
            long[] cur = new long[len];

            // For each cell, take the current value + max of its two parents
            for (int c = 0; c < len; c++) {
                long upLeft  = prev[c];       // value from top-left parent
                long upRight = prev[c + 1];   // value from top-right parent
                cur[c] = pyramid.get(r, c) + Math.max(upLeft, upRight);
            }

            // Move to the next row
            prev = cur;
        }

        // The bottom row has only one element (column 0)
        return prev[0];
    }
}
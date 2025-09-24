package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

import java.util.HashMap;
import java.util.Map;

/**
 * TASK: There is something wrong here. A few things actually... 
 */
public class NaivePyramidSolver implements PyramidSolver {

    // caching result to avoid recomputing
    private final Map<String, Long> memo = new HashMap<>();

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        return getTotalAbove(pyramid.getRows() - 1, 0, pyramid);
    }

//    private long getTotalAbove(int row, int column, Pyramid pyramid) {
//        //if (row == 0) return 0;
//        if (row == 0) return pyramid.get(0, column);
//        int myValue = pyramid.get(row, column);
//        long left  = myValue + getTotalAbove(row - 1, column, pyramid);
//        long right = myValue + getTotalAbove(row - 1, column + 1, pyramid);
//        return Math.max(left, right);
//    }

    /**
     * This implementation uses recursion to explore possible paths in the pyramid.
     * In the naive version, each subproblem (a given row/column position) was
     * recomputed many times, which led to exponential runtime and poor performance
     * on larger inputs.
     * To solve this, a HashMap is used for caching result. Each subproblem is identified
     * by a (row,column) key, and its result is cached after the first computation.
     * If the same subproblem is needed again, the cached value is returned immediately.
     *
     */
    private long getTotalAbove(int row, int column, Pyramid pyramid) {
        String key = makeKey(row, column);
        Long hit = memo.get(key);
        if (hit != null) return hit;

        long res;
        if (row == 0) {
            // base case: include top cell value (not 0)
            res = pyramid.get(0, column);
        } else {
            int myValue = pyramid.get(row, column);
            long left  = myValue + getTotalAbove(row - 1, column,     pyramid);
            long right = myValue + getTotalAbove(row - 1, column + 1, pyramid);
            res = Math.max(left, right);
        }

        memo.put(key, res);
        return res;
    }

    /**
     * method to build a unique key for memo
     * based on the current row and column.
     */
    private String makeKey(int row, int column) {
        return row + "," + column;
    }
}
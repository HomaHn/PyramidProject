package com.ncr.test.pyramid.solver;

import com.ncr.test.pyramid.solver.impl.NaivePyramidSolver;
import org.junit.Before;

public class NaivePyramidSolverTest extends AbstractPyramidSolverTest {
    @Before
    public void setUp() {
        this.solver = new NaivePyramidSolver();
    }
}

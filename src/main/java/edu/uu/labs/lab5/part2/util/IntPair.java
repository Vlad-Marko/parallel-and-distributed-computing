package edu.uu.labs.lab5.part2.util;

/**
 * A class to encapsulate a pair of integers, representing an edge in a graph.
 *
 * @param left  One item in the pair.
 * @param right One item in the pair.
 */
public record IntPair(int left, int right) {
    /**
     * Constructor.
     *
     * @param left  One item in pair
     * @param right One item in pair
     */
    public IntPair {
    }

    /**
     * {@inheritDoc}
     */
    @SuppressWarnings("unchecked")
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if ((o == null) || (o.getClass() != this.getClass())) {
            return false;
        }
        final IntPair p = (IntPair) o;
        return p.left == left && p.right == right;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format("<%d,%d>", left, right);
    }
}

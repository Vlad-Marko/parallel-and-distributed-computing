package edu.uu.labs.lab5.part2.boruvka.parallel;

import edu.uu.labs.lab5.part2.boruvka.BoruvkaFactory;

import edu.uu.labs.lab5.part2.ParBoruvka.ParComponent;
import edu.uu.labs.lab5.part2.ParBoruvka.ParEdge;

/**
 * A factory for generating components and edges when performing a parallel
 * traversal.
 */
public final class ParBoruvkaFactory
        implements BoruvkaFactory<ParComponent, ParEdge> {
    /**
     * {@inheritDoc}
     */
    @Override
    public ParComponent newComponent(final int nodeId) {
        return new ParComponent(nodeId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ParEdge newEdge(final ParComponent from, final ParComponent to,
            final double weight) {
        return new ParEdge(from, to, weight);
    }
}

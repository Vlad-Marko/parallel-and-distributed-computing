package druzhytskyi.edu.uu.labs.lab4.part1;


import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class CoarseLists {

    private CoarseLists() {
    }

    public static final class CoarseList extends ListSet {

        private final ReentrantLock lock = new ReentrantLock();

        public CoarseList() {
            super();
        }

        @Override
        boolean add(final Integer object) {
            lock.lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                if (object.equals(curr.object)) {
                    return false;
                } else {
                    final Entry entry = new Entry(object);
                    entry.next = curr;
                    pred.next = entry;
                    return true;
                }
            } finally {
                lock.unlock();
            }
        }

        @Override
        boolean remove(final Integer object) {
            lock.lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                if (object.equals(curr.object)) {
                    pred.next = curr.next;
                    return true;
                } else {
                    return false;
                }
            } finally {
                lock.unlock();
            }
        }

        @Override
        boolean contains(final Integer object) {
            lock.lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                return object.equals(curr.object);
            } finally {
                lock.unlock();
            }
        }
    }

    public static final class RWCoarseList extends ListSet {

        private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

        public RWCoarseList() {
            super();
        }

        @Override
        boolean add(final Integer object) {
            rwLock.writeLock().lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                if (object.equals(curr.object)) {
                    return false;
                } else {
                    final Entry entry = new Entry(object);
                    entry.next = curr;
                    pred.next = entry;
                    return true;
                }
            } finally {
                rwLock.writeLock().unlock();
            }
        }

        @Override
        boolean remove(final Integer object) {
            rwLock.writeLock().lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                if (object.equals(curr.object)) {
                    pred.next = curr.next;
                    return true;
                } else {
                    return false;
                }
            } finally {
                rwLock.writeLock().unlock();
            }
        }

        @Override
        boolean contains(final Integer object) {
            rwLock.readLock().lock();
            try {
                Entry pred = this.head;
                Entry curr = pred.next;
                while (curr.object.compareTo(object) < 0) {
                    pred = curr;
                    curr = curr.next;
                }
                return object.equals(curr.object);
            } finally {
                rwLock.readLock().unlock();
            }
        }
    }
}
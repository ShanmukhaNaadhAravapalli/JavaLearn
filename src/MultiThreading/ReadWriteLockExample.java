package MultiThreading;
import java.util.concurrent.locks.*;

class SharedData {
    private int value = 0;
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

    // Read method: can be called by multiple threads at once
    public int read() {
        rwLock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reading value: " + value);
            return value;
        } finally {
            rwLock.readLock().unlock();
        }
    }

    // Write method: only one thread at a time
    public void write(int newValue) {
        rwLock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " writing value: " + newValue);
            value = newValue;
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}

public class ReadWriteLockExample {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Runnable reader = () -> {
            for (int i = 0; i < 3; i++) {
                data.read();
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            }
        };

        Runnable writer = () -> {
            for (int i = 0; i < 2; i++) {
                data.write((int) (Math.random() * 100));
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            }
        };

        Thread t1 = new Thread(reader, "Reader-1");
        Thread t2 = new Thread(reader, "Reader-2");
        Thread t3 = new Thread(writer, "Writer");

        t1.start();
        t2.start();
        t3.start();
    }
}

/*
How it works:
1) Multiple readers can hold the readLock and read simultaneously.
2) Only one writer can hold the writeLock at a time, and it blocks all readers when writing.
3) This is useful when reads are much more frequent than writes, increasing performance.
 */


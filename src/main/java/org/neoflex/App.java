package org.neoflex;

public class App {
    private static Integer index = 0;
    private static final Object lock = new Object();

    public static void main( String[] args ){
        Thread writeEvenNumbers = new Thread(() -> {
            while (true) {
                synchronized (lock){
                    while (index % 2 == 0) {
                        try {
                            Thread.sleep(1000);
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    System.out.println(index++);
                    lock.notifyAll();
                }
            }
        });

        Thread writeOddNumbers = new Thread(() -> {
            while (true) {
                synchronized (lock){
                    while (index % 2 != 0) {
                        try {
                            Thread.sleep(1000);
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    System.out.println(index++);
                    lock.notifyAll();
                }
            }
        });

        writeOddNumbers.start();
        writeEvenNumbers.start();

    }
}

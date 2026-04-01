package org.neoflex;

public class App {
    private static Integer index = 0;
    private static final Object lock = new Object();
    private static final int MAX_NUMBER = 99;

    public static void main(String[] args) {
        Thread writeEvenNumbers = new Thread(() -> {
            while (index <= MAX_NUMBER) {
                synchronized (lock) {
                    while (index % 2 == 0 && index <= MAX_NUMBER) {
                        try {
                            Thread.sleep(300);
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (index <= MAX_NUMBER) {
                        System.out.println(Thread.currentThread().getName() + ": " + index++);
                        lock.notifyAll();
                    }
                }
            }
        }, "EvenThread");

        Thread writeOddNumbers = new Thread(() -> {
            while (index <= MAX_NUMBER) {
                synchronized (lock) {
                    while (index % 2 != 0 && index <= MAX_NUMBER) {
                        try {
                            Thread.sleep(300);
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    if (index <= MAX_NUMBER) {
                        System.out.println(Thread.currentThread().getName() + ": " + index++);
                        lock.notifyAll();
                    }
                }
            }
        }, "OddThread");

        writeOddNumbers.start();
        writeEvenNumbers.start();

        try {
            writeOddNumbers.join();
            writeEvenNumbers.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Программа завершена");
    }
}
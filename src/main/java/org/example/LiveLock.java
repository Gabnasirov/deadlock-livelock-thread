package org.example;

public class LiveLock {

    static class Worker {
        private String name;
        private boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public void work(Worker other) {
            while (active) {
                if (other.active) {
                    System.out.println(name + " уступает " + other.name);
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    continue;
                }

                System.out.println(name + " работает");
                active = false;
            }
        }
    }

    public static void main(String[] args) {

        Worker worker1 = new Worker("Worker1");
        Worker worker2 = new Worker("Worker2");

        new Thread(() -> worker1.work(worker2)).start();
        new Thread(() -> worker2.work(worker1)).start();
    }
}
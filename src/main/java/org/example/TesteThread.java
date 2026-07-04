package org.example;

public class TesteThread {

    public static void main(String[] args) {

        Runnable tarefa = () -> {
            while (true) {
                System.out.println(Thread.currentThread().getName());

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        for (int i = 0; i < 5; i++) {
            new Thread(tarefa, "worker-" + i).start();
        }

    }

}

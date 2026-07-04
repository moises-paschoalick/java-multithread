package org.example;

public class Threads_1 {
    public static void main(String[] args) {

        // Thread atual
        Thread t = Thread.currentThread();
        System.out.println(t.getName()); // main

        // Nova thread
        Thread t1 = new Thread(new MeuRunnable());
        //t1.run(); // apenas executando na mesma thread
        t1.start(); // executando em uma nova tread
        //t1.run();
        //System.out.printf(t1.getName());

        Thread t2 = new Thread(
                () -> System.out.printf("Inscreva-se no canal")); // Não precisa ficar criando uma nova classe
        t2.start();
        //t2.start(); // Erro não pode iniciar uma treath mais de uma vez
    }
}
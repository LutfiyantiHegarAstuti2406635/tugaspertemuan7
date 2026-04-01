package javaapplication7;

public class Main {
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {

        StopWatch sw = new StopWatch();

        sw.start();

        for (int i = 0; i < 1000000; i++);

        sw.stop();

        System.out.println("Waktu: " + sw.getElapsedTime() + " ms");
    }
}

import java.util.concurrent.CompletableFuture;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final int resultado1[] = new int[1];
        final int resultado2[] = new int[1];

        treadExecucao(resultado1, resultado2);
        completableFutureExecucao();
    }

    private static void completableFutureExecucao() {
        CompletableFuture<Integer> fut1 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Estou na CompletableFuture 01");
            dormir(1000);
            return 10;
        });
        CompletableFuture<Integer> fut2 = CompletableFuture.supplyAsync(() -> {
            System.out.println("Estou na CompletableFuture 02");
            dormir(1000);
            return 20;
        });
        CompletableFuture<Integer> resultadoFinal = fut1.thenCombine(fut2, Integer::sum);
        resultadoFinal.thenAccept(soma -> System.out.println(soma));
        resultadoFinal.join();
    }

    private static void treadExecucao(int[] resultado1, int[] resultado2) {
        Runnable r1 = () -> {
            System.out.println("Estou na thread 01");
            dormir(1000);
            resultado1[0] = 10;
        };

        Runnable r2 = () -> {
            System.out.println("Estou na thread 01");
            dormir(1000);
            resultado2[0] = 20;
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Resultado = " + (resultado1[0] + resultado2[0]));
    }

    private static void dormir(int tempo) {
        try {
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
